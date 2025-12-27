package com.example.authService.controller;

import com.example.authService.entites.RefreshToken;
import com.example.authService.model.UserInfoDto;
import com.example.authService.response.JwtResponseDTO;
import com.example.authService.service.JwtService;
import com.example.authService.service.RefreshTokenService;
import com.example.authService.service.UserDetailServiceImple;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @Autowired
    private JwtService jwtService;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @Autowired
    private UserDetailServiceImple userDetailService;

    @PostMapping("auth/v1/signup")

    public ResponseEntity SignUp(@RequestBody UserInfoDto userInfoDto){
        try{
            Boolean isSignUped = userDetailService.signUp(userInfoDto);
            if(Boolean.FALSE.equals(isSignUped)) {
                return new ResponseEntity<>("User Already Exist", HttpStatus.BAD_REQUEST);
            }

        RefreshToken refreshToken = refreshTokenService.createRefreshToken(userInfoDto.getUserName());
        String jwtToken = jwtService.GenerateToken(userInfoDto.getUserName());
        return new ResponseEntity<>(JwtResponseDTO.builder().accessToken(jwtToken).token(refreshToken.getToken()).build(),HttpStatus.OK);
        }catch (Exception ex){
            return  new ResponseEntity<>("Exception in our user service",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
