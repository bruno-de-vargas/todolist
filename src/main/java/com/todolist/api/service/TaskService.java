package com.todolist.api.service;

import com.todolist.api.domain.Category;
import com.todolist.api.domain.Task;
import com.todolist.api.domain.User;
import com.todolist.api.dto.TaskDTO;
import com.todolist.api.exception.ResourceNotFoundException;
import com.todolist.api.repository.CategoryRepository;
import com.todolist.api.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class TaskService {
    public final TaskRepository taskRepository;
    public final CategoryRepository categoryRepository;

    public TaskService(TaskRepository taskRepository, CategoryRepository categoryRepository) {
        this.taskRepository = taskRepository;
        this.categoryRepository = categoryRepository;
    }

    public Task createTask(TaskDTO data, User user) {
        Category category = categoryRepository.findById(data.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        Task task = new Task();
        task.setTitle(data.title());
        task.setDescription(data.description());
        task.setCategory(category);
        task.setUser(user);
        task.setStatus("PENDING");
        task.setStartTime(data.startTime());
        task.setEndTime(data.endTime());
        return taskRepository.save(task);
    }


    public Task updateTask(UUID taskId, User user, TaskDTO data) {
        Task task = taskRepository.findByIdAndUser(taskId, user)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        Category category = categoryRepository.findById(data.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        if (data.title() != null) task.setTitle(data.title());
        if (data.description() != null) task.setDescription(data.description());
        if (data.startTime() != null) task.setStartTime(data.startTime());
        if (data.endTime() != null) task.setEndTime(data.endTime());
        if (data.status() != null) task.setStatus(data.status());
        if (category != null) task.setCategory(category);
        return taskRepository.save(task);
    }

    public Task getTaskById(UUID taskId, User user){
        return taskRepository.findByIdAndUser(taskId, user).orElseThrow(() -> new ResourceNotFoundException("Task not found"));
    }

    public List<Task> getTasks(User user, UUID categoryId, LocalDateTime start, LocalDateTime end) {
        if (categoryId != null) {
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
            return taskRepository.findByUserAndCategoryAndStartTimeBetween(user, category, start, end);
        } else {
            return taskRepository.findByUserAndStartTimeBetween(user, start, end);
        }
    }

    public void deleteTask(UUID taskId, User user) {
        Task task = taskRepository.findByIdAndUser(taskId, user).orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        taskRepository.delete(task);
    }
}
