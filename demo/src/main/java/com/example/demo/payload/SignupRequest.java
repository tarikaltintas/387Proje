package com.example.demo.payload;

import lombok.Data;
import java.util.Set;

@Data
public class SignupRequest {
    private String email;
    private String password;
    private String fullName;
    private Set<String> role; // Kullanıcı hangi rollerle kayıt oluyor?
}