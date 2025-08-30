package com.todolist.api.service;

import com.todolist.api.domain.Category;
import com.todolist.api.domain.Task;
import com.todolist.api.domain.User;
import com.todolist.api.dto.CategoryDTO;
import com.todolist.api.exception.BadRequestException;
import com.todolist.api.exception.ResourceNotFoundException;
import com.todolist.api.repository.CategoryRepository;
import com.todolist.api.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CategoryService {
    public final CategoryRepository categoryRepository;
    public final TaskRepository taskRepository;

    public CategoryService(CategoryRepository categoryRepository, TaskRepository taskRepository) {
       this.categoryRepository = categoryRepository;
       this.taskRepository = taskRepository;
    }


    public Category createCategory(CategoryDTO data, User user) {
        Category category = new Category();
        category.setTitle(data.title());
        category.setColor(data.color());
        category.setUser(user);
        return categoryRepository.save(category);
    }

    public List<Category> getUserCategories(User user) {
        return categoryRepository.findByUser(user);
    }


    public void deleteCategory(UUID categoryId, User user) {
        Category category = categoryRepository.findByIdAndUser(categoryId, user)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        List<Task> tasks = taskRepository.findByUserAndCategory(user, category);
        if (!tasks.isEmpty()) {
            throw new BadRequestException("Cannot delete category because it has tasks");
        }
        categoryRepository.delete(category);
    }
}
