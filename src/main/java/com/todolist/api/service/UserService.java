package com.todolist.api.service;

import com.todolist.api.domain.User;
import com.todolist.api.dto.UserCreationResponse;
import com.todolist.api.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserCreationResponse createOrGetUser(String email, String googleId) {
        Optional<User> existing = userRepository.findByGoogleId(googleId);
        if (existing.isPresent()) {
            return new UserCreationResponse(existing.get(), false);
        } else {
            User user = new User();
            user.setEmail(email);
            user.setGoogleId(googleId);
            return new UserCreationResponse(userRepository.save(user), true);
        }
    }
}
