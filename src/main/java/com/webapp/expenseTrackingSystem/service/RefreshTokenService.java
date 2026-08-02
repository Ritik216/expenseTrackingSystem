package com.webapp.expenseTrackingSystem.service;

import com.webapp.expenseTrackingSystem.entities.RefreshToken;
import com.webapp.expenseTrackingSystem.entities.UserInfo;
import com.webapp.expenseTrackingSystem.repository.RefreshTokenRepo;
import com.webapp.expenseTrackingSystem.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenService {
    @Autowired
    private RefreshTokenRepo refreshTokenRepo;;

    @Autowired
    private UserRepo userRepo;

    public RefreshToken createRefreshToken(String userName){
        UserInfo userInfoExtracted = userRepo.findByUserName(userName);
        RefreshToken refreshToken = RefreshToken.builder()
                .userInfo(userInfoExtracted).
                token(UUID.randomUUID().toString()).
                expiryDate(Instant.now().plusMillis(6000000))
                .build();
//        RefreshToken refreshToken = new RefreshToken(1,UUID.randomUUID().toString(),Instant.now().plusMillis(600000),userInfoExtracted);
        return refreshTokenRepo.save(refreshToken);
    }

    // Logic mein gadbag hai isme ye instant time se compare kr rha then what is the use of refresh token in the db...
    public RefreshToken verifyExpiration(RefreshToken token){
        if(token.getExpiryDate().compareTo(Instant.now())<0){
            refreshTokenRepo.delete(token);
            throw new RuntimeException(token.getToken() + "Refresh token expired. Please make a new login!");
        }
        return token;
    }

    public RefreshToken verifyExpirationDate(RefreshToken token){
        Optional<RefreshToken> refreshTokenExtracted = refreshTokenRepo.findByToken(token.getToken());
        if(Objects.nonNull(refreshTokenExtracted)){
            if(token.getExpiryDate().compareTo(refreshTokenExtracted.get().getExpiryDate())<0){
                refreshTokenRepo.delete(token);
                throw new RuntimeException(token.getToken() + "Refresh token expired. Please make a new login!");
            }
            return token;
        }
        throw new RuntimeException(token.getToken() + "Token does not exist...");
    }

    public Optional<RefreshToken> findByToken(String token){
        return refreshTokenRepo.findByToken(token);
    }
}
