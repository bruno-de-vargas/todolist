package com.todolist.api.repository;

import com.todolist.api.domain.Category;
import com.todolist.api.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {
    Optional<Category> findByIdAndUser(UUID id, User user);
    List<Category> findByUser(User user);
}

