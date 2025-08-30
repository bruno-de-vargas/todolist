package com.todolist.api.controller;

import com.todolist.api.domain.Task;
import com.todolist.api.domain.User;
import com.todolist.api.dto.TaskDTO;
import com.todolist.api.dto.UserCreationResponse;
import com.todolist.api.service.TaskService;
import com.todolist.api.service.UserService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;
    private final UserService userService;

    public TaskController(TaskService taskService, UserService userService) {
        this.taskService = taskService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<Task> create(@RequestBody TaskDTO body, @AuthenticationPrincipal Jwt jwt) {
        UserCreationResponse response = userService.createOrGetUser(
                jwt.getClaimAsString("email"),
                jwt.getSubject()
        );

        User user = response.user();
        Task task = taskService.createTask(body,  user);
        return ResponseEntity.status(201).body(task);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> update(@PathVariable("id") UUID taskId,
                                       @AuthenticationPrincipal Jwt jwt,
                                       @RequestBody TaskDTO body) {
        UserCreationResponse response = userService.createOrGetUser(
                jwt.getClaimAsString("email"),
                jwt.getSubject()
        );

        User user = response.user();
        Task task = taskService.updateTask(taskId, user, body);
        return  ResponseEntity.ok(task);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable("id") UUID taskId, @AuthenticationPrincipal Jwt jwt) {
        UserCreationResponse response = userService.createOrGetUser(
                jwt.getClaimAsString("email"),
                jwt.getSubject()
        );

        User user = response.user();

        Task task = taskService.getTaskById(taskId, user);
        return ResponseEntity.ok(task);
    }

    @GetMapping
    public ResponseEntity<List<Task>> get(@AuthenticationPrincipal Jwt jwt,
                                               @RequestParam(required = false) UUID categoryId,
                                               @RequestParam
                                                   @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
                                               @RequestParam
                                                   @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        UserCreationResponse response = userService.createOrGetUser(
                jwt.getClaimAsString("email"),
                jwt.getSubject()
        );

        User user = response.user();
        List<Task> tasks = taskService.getTasks(user, categoryId, start, end);
        return ResponseEntity.status(200).body(tasks);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") UUID taskId, @AuthenticationPrincipal Jwt jwt) {
        UserCreationResponse response = userService.createOrGetUser(
                jwt.getClaimAsString("email"),
                jwt.getSubject()
        );

        User user = response.user();
        taskService.deleteTask(taskId, user);
        return ResponseEntity.status(204).build();
    }
}
