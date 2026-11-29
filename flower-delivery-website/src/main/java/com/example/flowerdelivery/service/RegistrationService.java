package com.example.flowerdelivery.service;

import com.example.flowerdelivery.model.AppUser;
import com.example.flowerdelivery.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {
    private final UserRepository users;
    private final PasswordEncoder encoder;

    public RegistrationService(UserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }

    public void register(String username, String password, String fullName, String email) {
        if (users.existsByUsername(username)) throw new IllegalArgumentException("Username is already taken.");
        if (users.existsByEmail(email)) throw new IllegalArgumentException("Email is already registered.");
        users.save(new AppUser(username, encoder.encode(password), fullName, email, "ROLE_CUSTOMER"));
    }
}
