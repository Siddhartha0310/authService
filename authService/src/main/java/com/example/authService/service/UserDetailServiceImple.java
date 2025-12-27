package com.example.authService.service;

import com.example.authService.entites.UserInfo;
import com.example.authService.model.UserInfoDto;
import com.example.authService.repositary.UserRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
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
@AllArgsConstructor
@Data
public class UserDetailServiceImple implements UserDetailsService {

    @Autowired
    private final UserRepository userRepository;

    @Autowired
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
        UserInfo user = userRepository.findByUserName(userName);
        if (user == null) {
            throw new UsernameNotFoundException("Could not found the user in the database");
        }
        return new CustomUserService(user);
    }

    public UserInfo checkIfUserAlreadyExist(UserInfoDto userInfoDto) {
         return userRepository.findByUserName(userInfoDto.getUserName());
    }

    public Boolean signUp(UserInfoDto userInfoDto){
        userInfoDto.setPassword(passwordEncoder.encode(userInfoDto.getPassword()));
        if(Objects.nonNull(checkIfUserAlreadyExist(userInfoDto))){
            return false;
        }

        // 4. Build and save the UserInfo entity properly
        UserInfo userInfo = UserInfo.builder()
                .userName(userInfoDto.getUserName())
                .passwords(userInfoDto.getPassword())
                .roles(new HashSet<>())
                .build();
        userRepository.save(userInfo);
        return true;
    }
}