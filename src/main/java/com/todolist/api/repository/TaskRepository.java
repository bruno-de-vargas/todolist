package com.todolist.api.repository;

import com.todolist.api.domain.Category;
import com.todolist.api.domain.Task;
import com.todolist.api.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {

    List<Task> findByUserAndCategoryAndStartTimeBetween(User user,
                                                        Category category,
                                                        LocalDateTime start,
                                                        LocalDateTime end);

    List<Task> findByUserAndStartTimeBetween(User user, LocalDateTime start, LocalDateTime end);

    Optional<Task> findByIdAndUser(UUID id, User user);

    List<Task> findByUserAndCategory(User user, Category category);
}
