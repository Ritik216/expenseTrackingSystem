package com.webapp.expenseTrackingSystem.entities;

import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Data
@AllArgsConstructor
//@NoArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Builder
//@JsonNaming(PropertyNamingStrategy.SnakeCaseStrategy.class)
@Table(name = "tokens", schema = "authService")
public class RefreshToken {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "token")
    private String token;
    @Column(name = "expiry_date")
    private Instant expiryDate;

    @OneToOne()
    @JoinColumn(name = "id",referencedColumnName = "user_id")
    private UserInfo userInfo;
}
