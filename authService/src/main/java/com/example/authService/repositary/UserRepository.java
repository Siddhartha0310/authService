package com.example.authService.repositary;

import com.example.authService.entites.UserInfo;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<UserInfo,Long>{
    public UserInfo findByUserName(String userName);
}
