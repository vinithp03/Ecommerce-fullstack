package com.ecommerce.user_service.service;

import com.ecommerce.user_service.dto.LoginRequest;
import com.ecommerce.user_service.dto.LoginResponse;
import com.ecommerce.user_service.entity.User;
import com.ecommerce.user_service.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.authentication.BadCredentialsException;

import java.util.Optional;

@Service
public class AuthService {

    final private PasswordEncoder passwordEncoder;
    final private UserRepository userRepository;

    public AuthService(PasswordEncoder passwordEncoder, UserRepository userRepository) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    public LoginResponse authenticate(String email,String password) {

        Optional<User> user = userRepository.findByUserEmail(email);

        if (user.isEmpty()) {
            throw new BadCredentialsException("Invalid email or password");
        }

        User existingUser = user.get();

        boolean checkPassword = passwordEncoder.matches(password,existingUser.getPasswordHash());

        if (!checkPassword)
            throw new BadCredentialsException("Invalid email or password");

        return new LoginResponse("accessToken","bearer");
    }


}
