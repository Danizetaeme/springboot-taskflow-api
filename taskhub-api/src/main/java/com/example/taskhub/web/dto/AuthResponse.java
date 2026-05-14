package com.example.taskhub.web.dto;

public record AuthResponse(String token, String tokenType, String email, String fullName, String role) {
}
