package com.example.authService.service;

import com.example.authService.entites.UserInfo;
import com.example.authService.entites.UserRole;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CustomUserService extends UserInfo implements UserDetails {
    private  String userName;
    private String password;

    Collection<? extends GrantedAuthority> authorities;

    public  CustomUserService(UserInfo byUserName){
        this.userName=byUserName.getUserName();
        this.password=byUserName.getPasswords();
        List<GrantedAuthority>auths = new ArrayList<>();
        for(UserRole userRole : byUserName.getRoles()){
            auths.add(new SimpleGrantedAuthority(userRole.getName().toUpperCase()));
        }
        this.authorities =auths;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public @Nullable String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return userName;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
}
