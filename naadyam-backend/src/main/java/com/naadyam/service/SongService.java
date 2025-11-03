package com.naadyam.service;

import com.naadyam.model.Category;
import com.naadyam.model.Song;
import com.naadyam.repository.CategoryRepository;
import com.naadyam.repository.SongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class SongService {
    
    @Autowired
    private SongRepository songRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Value("${file.upload.dir}")
    private String uploadDir;
    
    public List<Song> getAllSongs() {
        return songRepository.findAll();
    }
    
    public Song getSongById(Long id) {
        return songRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Song not found"));
    }
    
    public List<Song> searchSongs(String query) {
        return songRepository.searchSongs(query);
    }
    
    public List<Song> getSongsByCategory(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        return songRepository.findByCategory(category);
    }
    
    public List<Song> getTrendingSongs() {
        return songRepository.findTrendingSongs();
    }
    
    public List<Song> getRecentSongs() {
        return songRepository.findTop10ByOrderByCreatedAtDesc();
    }
    
    public Song uploadSong(String title, String artist, Long categoryId, 
                          MultipartFile file, MultipartFile coverImage, 
                          Integer duration, Long userId) throws IOException {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        
        String fileUrl = saveFile(file);
        String coverImageUrl = coverImage != null ? saveFile(coverImage) : null;
        
        Song song = new Song();
        song.setTitle(title);
        song.setArtist(artist);
        song.setCategory(category);
        song.setFileUrl(fileUrl);
        song.setCoverImageUrl(coverImageUrl);
        song.setDuration(duration);
        song.setUploadedBy(userId);
        song.setPlayCount(0L);
        
        return songRepository.save(song);
    }
    
    public void incrementPlayCount(Long songId) {
        Song song = getSongById(songId);
        song.setPlayCount(song.getPlayCount() + 1);
        songRepository.save(song);
    }
    
    private String saveFile(MultipartFile file) throws IOException {
        String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        Path uploadPath = Paths.get(uploadDir);
        
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        
        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath);
        
        return "/uploads/" + fileName;
    }
}
