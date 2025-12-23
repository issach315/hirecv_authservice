package com.hirecv.auth.service;

import com.hirecv.auth.dto.request.LoginRequest;
import com.hirecv.auth.dto.response.AuthResponse;
import com.hirecv.auth.entity.RefreshToken;
import com.hirecv.auth.entity.User;
import com.hirecv.auth.repository.UserRepository;
import com.hirecv.auth.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByUserEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!user.getIsActive()) {
            throw new RuntimeException("User account is inactive");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getUserPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        // Update last login
        user.setLastLoginAt(LocalDateTime.now());
        userRepository.save(user);

        // Generate tokens
        String accessToken = tokenProvider.generateAccessToken(user);
        String refreshTokenString = tokenProvider.generateRefreshToken(user);

        // Save refresh token
        refreshTokenService.createRefreshToken(user, refreshTokenString);

        return buildAuthResponse(user, accessToken, refreshTokenString);
    }

    private AuthResponse buildAuthResponse(User user, String accessToken, String refreshToken) {
        return new AuthResponse(
                accessToken,
                refreshToken,
                user.getUserId(),
                user.getUserEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getUserRole().name(),
                user.getTenantClientId(),
                user.getTenantClient() != null ? user.getTenantClient().getClientName() : null
        );
    }
}