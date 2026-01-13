package com.sangle.backend.DTO.Request;//package DTO;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequest {
    String email;
    String password;

    // Thêm getter methods thủ công
    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}