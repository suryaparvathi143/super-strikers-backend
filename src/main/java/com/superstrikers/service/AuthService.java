package com.superstrikers.service;

import com.superstrikers.dto.*;
import com.superstrikers.entity.User;
import com.superstrikers.repository.UserRepository;
import com.superstrikers.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final UserDetailsService userDetailsService;

    public UserDto register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new RuntimeException("Email already registered");
        }
        User user = User.builder()
                .name(req.getName())
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .cricketRole(req.getCricketRole())
                .phone(req.getPhone())
                .jerseyNumber(req.getJerseyNumber())
                .bio(req.getBio())
                .build();
        return UserDto.from(userRepository.save(user));
    }

    public JwtResponse login(AuthRequest req) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
        UserDetails userDetails = userDetailsService.loadUserByUsername(req.getEmail());
        String token = jwtUtil.generateToken(userDetails);
        User user = userRepository.findByEmail(req.getEmail()).orElseThrow();
        return new JwtResponse(token, user.getId(), user.getName(), user.getEmail(),
                user.getRole().name(),
                user.getCricketRole() != null ? user.getCricketRole().name() : null,
                user.getPhotoPath());
    }
}
