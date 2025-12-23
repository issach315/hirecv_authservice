package com.hirecv.auth.service;

import com.hirecv.auth.entity.RefreshToken;
import com.hirecv.auth.entity.User;
import com.hirecv.auth.repository.RefreshTokenRepository;
import com.hirecv.auth.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class RefreshTokenService {

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Autowired
    private JwtTokenProvider tokenProvider;

    /**
     * Create or replace refresh token for a user
     */
    @Transactional
    public RefreshToken createRefreshToken(User user, String tokenString) {

        // 1️⃣ Delete existing refresh tokens for user
        refreshTokenRepository.deleteByUser_UserId(user.getUserId());

        // 2️⃣ Calculate expiry
        LocalDateTime expiryDate = LocalDateTime.now()
                .plusSeconds(tokenProvider.getRefreshTokenExpiration() / 1000);

        // 3️⃣ Create new refresh token
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUser(user);
        refreshToken.setRefreshToken(tokenString);
        refreshToken.setExpiryDate(expiryDate);
        refreshToken.setIsRevoked(false);

        // 4️⃣ Save
        return refreshTokenRepository.save(refreshToken);
    }

    /**
     * Verify refresh token validity
     */
    @Transactional
    public RefreshToken verifyExpiration(RefreshToken token) {

        if (token.isExpired() || Boolean.TRUE.equals(token.getIsRevoked())) {
            refreshTokenRepository.delete(token);
            throw new RuntimeException("Refresh token is expired or revoked");
        }

        return token;
    }
}
