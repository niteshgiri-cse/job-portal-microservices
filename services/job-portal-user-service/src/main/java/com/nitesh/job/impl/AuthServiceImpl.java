package com.nitesh.job.impl;

import com.nitesh.job.domain.UserRole;
import com.nitesh.job.domain.UserStatus;
import com.nitesh.job.mapper.UserMapper;
import com.nitesh.job.modal.User;
import com.nitesh.job.payload.AuthResponse;
import com.nitesh.job.payload.LoginRequest;
import com.nitesh.job.payload.SignupRequest;
import com.nitesh.job.repository.UserRepository;
import com.nitesh.job.security.JwtProvider;
import com.nitesh.job.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    @Override
    public AuthResponse signup(SignupRequest req) throws Exception {
        if(userRepository.existsByEmail(req.getEmail())){
            throw  new Exception("Email Already registered"+req.getEmail());
        }
        if(req.getRole()== UserRole.ROLE_ADMIN){
            throw new Exception("cannot self-register as role admin");
        }
        User user=User.builder()
                .fullName(req.getFullName())
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .role(req.getRole())
                .phone(req.getPhone())
                .status(UserStatus.ACTIVE)
                .lastLogin(LocalDateTime.now())
                .build();
        User saveUser=userRepository.save(user);
        Authentication authentication=new UsernamePasswordAuthenticationToken(user.getEmail(),user.getPassword());
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt= jwtProvider.generateToken(authentication, user.getId());
        AuthResponse res=new AuthResponse();
        res.setTitle("welcome "+saveUser.getFullName());
        res.setMessage("Register Successfully");
        res.setJwt(jwt);
        res.setUser(UserMapper.toDTO(saveUser));
        return res;
    }

    @Override
    public AuthResponse login(LoginRequest req) {
        return null;
    }
}
