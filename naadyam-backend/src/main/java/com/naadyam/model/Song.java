package com.naadyam.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "songs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Song {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false)
    private String artist;
    
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
    
    @Column(nullable = false)
    private String fileUrl;
    
    private String coverImageUrl;
    
    private Integer duration;
    
    @Column(nullable = false)
    private Long uploadedBy;
    
    @Column(nullable = false)
    private Long playCount = 0L;
    
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
}
