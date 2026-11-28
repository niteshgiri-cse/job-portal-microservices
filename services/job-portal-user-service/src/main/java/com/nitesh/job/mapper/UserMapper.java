package com.nitesh.job.mapper;

import com.nitesh.job.dto.response.UserResponse;
import com.nitesh.job.modal.User;
import com.nitesh.job.repository.UserRepository;

public class UserMapper {
    public static UserResponse toDTO(User user){
        UserResponse dto=new UserResponse();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setFullName(user.getFullName());
        dto.setPhone(user.getPhone());
        dto.setProfileImage(user.getProfileImage());
        dto.setRole(user.getRole());
        dto.setStatus(user.getStatus());
        dto.setLastLogin(user.getLastLogin());
        dto.setCreatedAt(user.getCreatedAt());
        return dto;
    }
}
