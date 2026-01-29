package com.webapp.expenseTrackingSystem.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
//@NoArgsConstructor
@Getter
@Setter
//@NoArgsConstructor
@Table(name = "roles", schema = "authService")
public class UserRole {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "role_id")
    private Long roleId;

    @Column(name = "role_name")
    private String roleName;

    public UserRole() {
    }
}
