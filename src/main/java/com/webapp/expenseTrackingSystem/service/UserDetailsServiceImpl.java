package com.webapp.expenseTrackingSystem.service;

import com.webapp.expenseTrackingSystem.entities.UserInfo;
import com.webapp.expenseTrackingSystem.eventProducer.UserInfoProducer;
import com.webapp.expenseTrackingSystem.model.UserInfoDto;
import com.webapp.expenseTrackingSystem.repository.UserRepo;
import com.webapp.expenseTrackingSystem.validation.UserCredValidation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Objects;
import java.util.UUID;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private final UserRepo userRepository;

    @Autowired
    private final PasswordEncoder passwordEncoder;

    @Autowired
    private UserInfoProducer userInfoProducer;

    private UserCredValidation userCredValidation;

    public UserDetailsServiceImpl(UserRepo userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserInfo userInfo = userRepository.findByUserName(username);
        if (userInfo == null) {
            throw new UsernameNotFoundException("Could not find user: " + username);
        }
        return new CustomUserDetails(userInfo);
    }

    public UserInfo checkIfUserAlreadyExists(UserInfoDto userInfoDto) {
        return userRepository.findByUserName(userInfoDto.getUserName());
    }

    public Boolean signupUser(UserInfoDto userInfoDto) {
//        @Valid UserDTO = userInfoDto;
        //Define a function to validate the username and email id and password
//        if(userCredValidation.setUserName(userInfoDto.getUserName()))
//        userCredValidation.setPassword(userInfoDto.getPassword());
        userInfoDto.setUserName(userInfoDto.getUserName());
        userInfoDto.setPassword(passwordEncoder.encode(userInfoDto.getPassword()));
        if(Objects.nonNull(checkIfUserAlreadyExists(userInfoDto))) {
            return false;
        }
        String userId = UUID.randomUUID().toString();
        userRepository.save(new UserInfo(userId, userInfoDto.getUserName(), userInfoDto.getPassword(),new HashSet<>()));
        // pushEventToQueue
//        userInfoProducer.sendEventtoKafka(userInfoDto);
        return true;
    }
}
