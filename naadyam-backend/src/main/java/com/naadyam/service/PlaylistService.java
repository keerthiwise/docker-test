package com.naadyam.service;

import com.naadyam.dto.PlaylistRequest;
import com.naadyam.model.Playlist;
import com.naadyam.model.Song;
import com.naadyam.model.User;
import com.naadyam.repository.PlaylistRepository;
import com.naadyam.repository.SongRepository;
import com.naadyam.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlaylistService {
    
    @Autowired
    private PlaylistRepository playlistRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private SongRepository songRepository;
    
    public List<Playlist> getUserPlaylists(Long userId) {
        return playlistRepository.findByUserId(userId);
    }
    
    public Playlist getPlaylistById(Long id) {
        return playlistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Playlist not found"));
    }
    
    public Playlist createPlaylist(PlaylistRequest request, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Playlist playlist = new Playlist();
        playlist.setName(request.getName());
        playlist.setDescription(request.getDescription());
        playlist.setUser(user);
        
        return playlistRepository.save(playlist);
    }
    
    public Playlist addSongToPlaylist(Long playlistId, Long songId, Long userId) {
        Playlist playlist = getPlaylistById(playlistId);
        
        if (!playlist.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized to modify this playlist");
        }
        
        Song song = songRepository.findById(songId)
                .orElseThrow(() -> new RuntimeException("Song not found"));
        
        playlist.getSongs().add(song);
        return playlistRepository.save(playlist);
    }
    
    public Playlist removeSongFromPlaylist(Long playlistId, Long songId, Long userId) {
        Playlist playlist = getPlaylistById(playlistId);
        
        if (!playlist.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized to modify this playlist");
        }
        
        Song song = songRepository.findById(songId)
                .orElseThrow(() -> new RuntimeException("Song not found"));
        
        playlist.getSongs().remove(song);
        return playlistRepository.save(playlist);
    }
    
    public void deletePlaylist(Long playlistId, Long userId) {
        Playlist playlist = getPlaylistById(playlistId);
        
        if (!playlist.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized to delete this playlist");
        }
        
        playlistRepository.delete(playlist);
    }
}
