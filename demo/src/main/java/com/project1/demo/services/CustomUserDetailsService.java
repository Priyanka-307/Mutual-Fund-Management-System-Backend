package com.project1.demo.services;

 // Custom Security Service: Bridges the H2 Database with Spring Security.
 // This class loads user-specific data (username, encrypted password, and roles)
 // from the UserRepository, allowing Spring to perform Authentication and Authorization.

import com.project1.demo.repositories.UserRepository;
import org.springframework.stereotype.Service;
import com.project1.demo.entities.User;

@Service
public class CustomUserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {
    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public org.springframework.security.core.userdetails.UserDetails loadUserByUsername(String username)
            throws org.springframework.security.core.userdetails.UsernameNotFoundException {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new org.springframework.security.core.userdetails.UsernameNotFoundException("User not found"));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole().name())
                .build();
    }
}
