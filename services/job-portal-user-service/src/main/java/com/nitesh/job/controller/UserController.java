package com.nitesh.job.controller;

import com.nitesh.job.dto.response.UserResponse;
import com.nitesh.job.mapper.UserMapper;
import com.nitesh.job.modal.User;
import com.nitesh.job.payload.UpdateUserRequest;
import com.nitesh.job.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/api/users/profile")
    public ResponseEntity<UserResponse> getProfile(@RequestHeader("X-User-Email")String email) throws Exception {
        User user=userService.getUserByEmail(email);
        return ResponseEntity.ok(UserMapper.toDTO(user));
    }

    @PostMapping("/api/users/profile")
    public ResponseEntity<UserResponse> updateProfile(@RequestHeader("X-User-Email")String email, @RequestBody UpdateUserRequest req) throws Exception {
        return ResponseEntity.ok(userService.updateProfile(email,req));
    }

    @GetMapping("/api/user/{userId}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long userId) throws Exception {
        User user=userService.getUserById(userId);
        return ResponseEntity.ok(UserMapper.toDTO(user));
    }

    @GetMapping("/api/users")
    public ResponseEntity<List<UserResponse>> getAllUsers(){
        return ResponseEntity.ok(UserMapper.toDTOList(userService.getAllUsers()));
    }
    @PatchMapping("/api/users/{userId}/suspend")
    public ResponseEntity<UserResponse> suspendUser(
            @PathVariable Long userId) throws Exception {

        return ResponseEntity.ok(userService.suspendUser(userId));
    }


    @PatchMapping("/api/users/{userId}/activate")
    public ResponseEntity<UserResponse> activateUser(
            @PathVariable Long userId) throws Exception {

        return ResponseEntity.ok(userService.activateUser(userId));
    }


    @DeleteMapping("/api/users/{userId}")
    public ResponseEntity<UserResponse> deleteUser(
            @PathVariable Long userId) throws Exception {

        return ResponseEntity.ok(userService.deleteUser(userId));
    }


}
