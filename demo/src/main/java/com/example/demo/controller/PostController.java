package com.example.demo.controller;

import com.example.demo.model.Category;
import com.example.demo.model.Post;
import com.example.demo.model.PostStatus;
import com.example.demo.model.User;
import com.example.demo.payload.MessageResponse;
import com.example.demo.payload.PostRequest;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.PostRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/posts")
public class PostController { // <--- Sınıf burada açılıyor

    // BAK: Kodlar sınıfın süslü parantezinin { İÇİNDE }

    @Autowired
    CategoryRepository categoryRepository; // Artık doğru yerde!

    @Autowired
    PostRepository postRepository;

    @Autowired
    UserRepository userRepository;

    // 1. Yeni Yazı Ekleme
    @PostMapping
    public ResponseEntity<?> createPost(@RequestBody PostRequest postRequest) {
        // Giriş yapan kullanıcıyı bul
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String email = userDetails.getUsername();
        User author = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));

        Post post = new Post();
        post.setTitle(postRequest.getTitle());
        post.setContent(postRequest.getContent());
        post.setFeaturedImg(postRequest.getFeaturedImg());
        post.setCreatedAt(LocalDateTime.now());
        post.setAuthor(author);

        // Status ayarı
        if ("PUBLISHED".equalsIgnoreCase(postRequest.getStatus())) {
            post.setStatus(PostStatus.PUBLISHED);
        } else {
            post.setStatus(PostStatus.DRAFT);
        }

        // Kategori Ekleme İşlemi
        if (postRequest.getCategoryId() != null) {
            Category category = categoryRepository.findById(postRequest.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Hata: Kategori bulunamadı!"));
            post.setCategory(category);
        }

        postRepository.save(post);

        return ResponseEntity.ok(new MessageResponse("Yazı başarıyla oluşturuldu!"));
    }

    // 2. Tüm Yazıları Listeleme
    @GetMapping
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }
}