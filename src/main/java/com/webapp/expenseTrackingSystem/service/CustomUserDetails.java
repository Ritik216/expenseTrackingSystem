package com.webapp.expenseTrackingSystem.service;

import com.webapp.expenseTrackingSystem.entities.UserInfo;
import com.webapp.expenseTrackingSystem.entities.UserRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

//@Service
public class CustomUserDetails extends UserRole implements UserDetails {
    private String username;
    private String password;
    Collection<? extends GrantedAuthority> authorities;
//    @Autowired
//    private UserInfo userInfo;
    public CustomUserDetails(UserInfo userInfo) {
        this.username = userInfo.getUserName();
        this.password = userInfo.getPassword();
        List<GrantedAuthority> auths = new ArrayList<GrantedAuthority>();
        for(UserRole roles: userInfo.getRoles()){
            auths.add(new SimpleGrantedAuthority(roles.getRoleName().toUpperCase()));
        }
        this.authorities = auths;
    }

    @Override
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    public void setAuthorities(Collection<? extends GrantedAuthority> authorities) {
        this.authorities = authorities;
    }
}