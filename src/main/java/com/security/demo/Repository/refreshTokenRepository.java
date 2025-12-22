package com.security.demo.Repository;

import com.security.demo.Entity.refreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface refreshTokenRepository extends JpaRepository<refreshToken, Long> {
    Optional<refreshToken> findByRefreshToken(String refreshToken);

    Optional<refreshToken> findRefreshTokenByUserId(long userId);

}
