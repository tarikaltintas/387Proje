package com.example.demo.payload;

import lombok.Data;

@Data
public class PostRequest {
    private String title;
    private String content;
    private String status;
    private String featuredImg;

    private Long categoryId; // <-- YENİ EKLENEN ALAN
}