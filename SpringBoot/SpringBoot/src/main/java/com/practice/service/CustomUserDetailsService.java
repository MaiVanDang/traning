package com.practice.service;

import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.*;

public class CustomUserDetailsService implements UserDetailsService {
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Giả lập user trong DB
        if (username.equals("admin")) {
               return new User("admin", "{noop}admin123", // {noop} nghĩa là không mã hoá
                    List.of(new SimpleGrantedAuthority("ROLE_ADMIN")));
        } else if (username.equals("user")) {
            return new User("user", "{noop}user123",
                    List.of(new SimpleGrantedAuthority("ROLE_USER")));
        }
        throw new UsernameNotFoundException("User not found: " + username);
    }
}
