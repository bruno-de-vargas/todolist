package com.todolist.api.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskDTO(
    String title,
    String description,
    UUID categoryId,
    String status,
    LocalDateTime startTime,
    LocalDateTime endTime
) {}
