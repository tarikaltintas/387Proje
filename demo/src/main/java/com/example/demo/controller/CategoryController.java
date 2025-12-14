package com.example.demo.controller;

import com.example.demo.model.Category;
import com.example.demo.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    CategoryRepository categoryRepository;

    // 1. Kategori Oluştur (Sadece adminler yapabilmeli ama şimdilik herkese açık yapalım test için)
    @PostMapping
    public ResponseEntity<?> createCategory(@RequestBody Category category) {
        categoryRepository.save(category);
        return ResponseEntity.ok("Kategori oluşturuldu: " + category.getName());
    }

    // 2. Kategorileri Listele
    @GetMapping
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
}