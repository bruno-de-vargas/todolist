package com.todolist.api.dto;

import com.todolist.api.domain.User;

public record UserCreationResponse(User user, boolean created) {}
