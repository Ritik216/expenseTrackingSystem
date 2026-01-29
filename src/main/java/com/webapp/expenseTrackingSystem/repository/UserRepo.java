package com.webapp.expenseTrackingSystem.repository;

import com.webapp.expenseTrackingSystem.entities.UserInfo;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends CrudRepository<UserInfo, Integer> {
//    Optional<UserInfo> findByI(String email);
    public UserInfo findByUserName(String userName);
}
