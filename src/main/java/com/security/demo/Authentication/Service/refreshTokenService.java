package com.security.demo.Authentication.Service;

import com.security.demo.Aspect.TrackExecution;
import com.security.demo.Entity.User;
import com.security.demo.Entity.refreshToken;
import com.security.demo.Repository.UserRepo;
import com.security.demo.Repository.refreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class refreshTokenService {
    private final refreshTokenRepository refreshTokenRepository;
    private final UserRepo userRepo;
    @Value("${jwt.expiry}")
    private long expiredAt;

    @TrackExecution
    public refreshToken createRefreshToken(String Email) {
        User user = userRepo.findByEmail(Email).orElseThrow(() -> new RuntimeException("User not found"));
        refreshToken checkRefreshToken = refreshTokenRepository.findRefreshTokenByUserId(user.getId()).orElse(new refreshToken());
        checkRefreshToken.setUser(user);
        checkRefreshToken.setExpiredAt(Instant.now().plusMillis(expiredAt));
        checkRefreshToken.setRefreshToken(java.util.UUID.randomUUID().toString());
        return refreshTokenRepository.save(checkRefreshToken);
    }

    public refreshToken verifyExpiration(String token) {
        refreshToken refreshTokens = refreshTokenRepository.findByRefreshToken(token).orElseThrow(() -> new RuntimeException("Refresh token not found"));
        if (refreshTokens.getExpiredAt().isBefore(Instant.now())) {
            refreshTokenRepository.delete(refreshTokens);
            throw new RuntimeException("Refresh token was expired. Please make a new login request");
        }
        return refreshTokens;
    }

    public void revokeRefreshToken(String token) {
        if (token == null || token.isBlank()) {
            return;
        }

        refreshTokenRepository.findByRefreshToken(token)
                .ifPresent(refreshTokenRepository::delete);
    }
}
