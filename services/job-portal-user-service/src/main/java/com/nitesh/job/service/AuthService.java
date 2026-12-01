package com.nitesh.job.service;

import com.nitesh.job.payload.AuthResponse;
import com.nitesh.job.payload.LoginRequest;
import com.nitesh.job.payload.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest req) throws Exception;
    AuthResponse login(LoginRequest req) throws Exception;
}
