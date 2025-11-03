package com.naadyam.repository;

import com.naadyam.model.Category;
import com.naadyam.model.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SongRepository extends JpaRepository<Song, Long> {
    List<Song> findByCategory(Category category);
    
    @Query("SELECT s FROM Song s WHERE LOWER(s.title) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(s.artist) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Song> searchSongs(@Param("query") String query);
    
    @Query("SELECT s FROM Song s ORDER BY s.playCount DESC")
    List<Song> findTrendingSongs();
    
    List<Song> findTop10ByOrderByCreatedAtDesc();
}
