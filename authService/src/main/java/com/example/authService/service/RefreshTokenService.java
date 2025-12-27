package com.example.authService.service;

import com.example.authService.entites.RefreshToken;
import com.example.authService.entites.UserInfo;
import com.example.authService.repositary.RefreshTokenRepository;
import com.example.authService.repositary.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    RefreshTokenRepository refreshTokenRepository;

    public RefreshToken createRefreshToken(String username){
        UserInfo userInfoExtracted = userRepository.findByUserName(username);
        refreshTokenRepository.findByUserInfo(userInfoExtracted)
                .ifPresent(refreshTokenRepository::delete);
        RefreshToken refreshToken = RefreshToken.builder()
                .userInfo(userInfoExtracted)
                .token(UUID.randomUUID().toString())
                .expiryDate(Instant.now().plusMillis(60000))
                .build();
        return refreshTokenRepository.save(refreshToken);

    }

    public RefreshToken verifyExpiration(RefreshToken token){
        if(token.getExpiryDate().compareTo(Instant.now())<0){
            refreshTokenRepository.delete(token);
            throw new RuntimeException(token.getToken()+"Refresh token is expired and not valid");
        }
     return token;
    }
    public Optional<RefreshToken>findBytoken(String token){
        return refreshTokenRepository.findByToken(token);
    }
}
