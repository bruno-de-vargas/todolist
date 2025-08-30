package com.todolist.api.controller;

import com.todolist.api.domain.User;
import com.todolist.api.dto.UserCreationResponse;
import com.todolist.api.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public ResponseEntity<User> getMe(@AuthenticationPrincipal Jwt jwt) {
        String googleId = jwt.getSubject();
        String email = jwt.getClaimAsString("email");

        UserCreationResponse result = userService.createOrGetUser(email, googleId);

        if (result.created()) {
            return ResponseEntity.status(201).body(result.user());
        } else {
            return ResponseEntity.status(200).body(result.user());
        }
    }
}
