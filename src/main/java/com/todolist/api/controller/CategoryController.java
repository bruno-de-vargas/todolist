package com.todolist.api.controller;

import com.todolist.api.domain.Category;
import com.todolist.api.domain.User;
import com.todolist.api.dto.CategoryDTO;
import com.todolist.api.dto.UserCreationResponse;
import com.todolist.api.service.CategoryService;
import com.todolist.api.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;
    private final UserService userService;

    public CategoryController(CategoryService categoryService, UserService userService) {
        this.categoryService = categoryService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<Category> create(@RequestBody CategoryDTO body, @AuthenticationPrincipal Jwt jwt) {
        UserCreationResponse response = userService.createOrGetUser(
                jwt.getClaimAsString("email"),
                jwt.getSubject()
        );

        User user = response.user();
        Category category = categoryService.createCategory(body, user);
        return ResponseEntity.status(201).body(category);
    }

    @GetMapping
    public ResponseEntity<List<Category>> getCategories(@AuthenticationPrincipal Jwt jwt) {
        UserCreationResponse response = userService.createOrGetUser(
                jwt.getClaimAsString("email"),
                jwt.getSubject()
        );

        User user = response.user();
        List<Category> categories = categoryService.getUserCategories(user);
        return ResponseEntity.status(200).body(categories);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable("id") UUID categoryId,
                               @AuthenticationPrincipal Jwt jwt) {
        UserCreationResponse response = userService.createOrGetUser(
                jwt.getClaimAsString("email"),
                jwt.getSubject()
        );

        User user = response.user();
        categoryService.deleteCategory(categoryId, user);
        return ResponseEntity.status(204).build();
    }
}
