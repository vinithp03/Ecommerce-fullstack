package com.ecommerce.user_service.service;

import com.ecommerce.user_service.dto.UserResponse;
import com.ecommerce.user_service.entity.User;
import com.ecommerce.user_service.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

  public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
      this.userRepository = userRepository;
      this.passwordEncoder = passwordEncoder;
  }


  public UserResponse registerUser(String email, String password) {

    //check email exists
      boolean exists = userRepository.existsByUserEmail(email);

      if (exists) {
          throw new RuntimeException("User Account already exists");
      }

      String hashedPassword = passwordEncoder.encode(password);

      User user = new User();
      user.setUserEmail(email);
      user.setPasswordHash(hashedPassword);

      User savedUser = userRepository.save(user);

      return new UserResponse(
              savedUser.getUserId(),
              savedUser.getUserEmail(),
              savedUser.getAccountStatus(),
              savedUser.getJoinedAt());
  }

}
