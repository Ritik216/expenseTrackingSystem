package com.webapp.expenseTrackingSystem.controller;

import com.webapp.expenseTrackingSystem.entities.RefreshToken;
import com.webapp.expenseTrackingSystem.request.AuthRequestDTO;
import com.webapp.expenseTrackingSystem.request.RefreshTokenRequest;
import com.webapp.expenseTrackingSystem.response.JwtResponseDTO;
import com.webapp.expenseTrackingSystem.service.JwtService;
import com.webapp.expenseTrackingSystem.service.RefreshTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TokenController {
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @Autowired
    private JwtService jwtService;

    // Ye jab hmara refreshtoken expire hogya then hume login krke set krana pdega refresh token
    @PostMapping("auth/v1/login")
    public ResponseEntity<?> AuthenticateAndGetToken(@RequestBody AuthRequestDTO authRequestDTO){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequestDTO.getUserName(),authRequestDTO.getPassword()));
        if(authentication.isAuthenticated()){
            RefreshToken refreshToken = refreshTokenService.createRefreshToken(authRequestDTO.getUserName());
            String jwtToken = jwtService.GenerateToken(authRequestDTO.getUserName());
            return new ResponseEntity<>(JwtResponseDTO.builder().accessToken(jwtToken).token(refreshToken.getToken()).build(), HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Exception in user service",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Ye hum call krte jab hmara JWT expire hogya hai
    @PostMapping("auth/v1/refreshToken")
    public JwtResponseDTO refreshToken(@RequestBody RefreshTokenRequest refreshTokenRequest){
        return refreshTokenService.findByToken(refreshTokenRequest.getToken())
                .map(refreshTokenService::verifyExpiration)
                .map(RefreshToken::getUserInfo)
                .map(userInfo -> {
                    String accessToken = jwtService.GenerateToken(userInfo.getUserName());
                    return JwtResponseDTO.builder().accessToken(accessToken).token(refreshTokenRequest.getToken()).build();
                }).orElseThrow(()->new RuntimeException("Refresh token expired. Please login"));
    }
}
