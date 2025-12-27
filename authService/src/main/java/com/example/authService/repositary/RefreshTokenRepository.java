package com.example.authService.repositary;

import com.example.authService.entites.RefreshToken;
import com.example.authService.entites.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends CrudRepository<RefreshToken,Integer> {

    Optional<RefreshToken>findByToken(String token);
    Optional<RefreshToken> findByUserInfo(UserInfo userInfo);
}
