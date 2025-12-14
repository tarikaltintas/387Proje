package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "posts")
@Data
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long postId;

    // Hangi kullanıcı yazdı?
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User author;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content; // HTML içerik buraya gelecek

    @Enumerated(EnumType.STRING)
    private PostStatus status; // YAYINDA veya TASLAK

    private String featuredImg;
    // Post.java dosyasının içine eklenecek:

    @ManyToOne
    @JoinColumn(name = "category_id") // Bir yazının bir kategorisi olur
    private Category category;
    private LocalDateTime createdAt;
}


