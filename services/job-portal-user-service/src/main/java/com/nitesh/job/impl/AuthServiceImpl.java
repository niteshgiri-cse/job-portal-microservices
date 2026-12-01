package com.nitesh.job.impl;

import com.nitesh.job.domain.UserRole;
import com.nitesh.job.domain.UserStatus;
import com.nitesh.job.mapper.UserMapper;
import com.nitesh.job.modal.User;
import com.nitesh.job.payload.AuthResponse;
import com.nitesh.job.payload.LoginRequest;
import com.nitesh.job.payload.SignupRequest;
import com.nitesh.job.repository.UserRepository;
import com.nitesh.job.security.CustomUserDetailsService;
import com.nitesh.job.security.JwtProvider;
import com.nitesh.job.service.AuthService;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final CustomUserDetailsService customUserDetailsService;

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
    public AuthResponse login(LoginRequest req) throws Exception {
        Authentication authentication=authenticate(req.getEmail(),req.getPassword());
        SecurityContextHolder.getContext().setAuthentication(authentication);
        User user=userRepository.findByEmail(req.getEmail());

        String jwt=jwtProvider.generateToken(authentication,user.getId());
        user.setLastLogin(LocalDateTime.now());

        AuthResponse res=new AuthResponse();
        res.setTitle("welcome back "+user.getFullName());
        res.setMessage("Login Successfully");
        res.setJwt(jwt);
        res.setUser(UserMapper.toDTO(user));
        return res;
    }

    private Authentication authenticate(String email, String password) {

        UserDetails userDetails =
                customUserDetailsService.loadUserByUsername(email);

        if (!passwordEncoder.matches(password, userDetails.getPassword())) {
            throw new BadCredentialsException("Invalid email or password");
        }

        return new UsernamePasswordAuthenticationToken(
                userDetails,
                null,
                userDetails.getAuthorities()
        );
    }
}
