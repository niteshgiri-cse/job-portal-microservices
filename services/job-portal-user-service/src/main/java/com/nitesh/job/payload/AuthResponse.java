package com.nitesh.job.payload;

import com.nitesh.job.dto.response.UserResponse;
import com.nitesh.job.repository.UserRepository;
import lombok.Data;

@Data
public class AuthResponse {
    private String jwt;
    private String title;
    private String message;
    private UserResponse user;
}
