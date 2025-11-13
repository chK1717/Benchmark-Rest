package com.example.service;

import com.example.dao.CategoryDAO;
import com.example.model.Category;

import java.util.List;
import java.util.Optional;

public class CategoryService {
    
    private final CategoryDAO categoryDAO;
    
    public CategoryService() {
        this.categoryDAO = new CategoryDAO();
    }
    
    public Category createCategory(Category category) {
        return categoryDAO.save(category);
    }
    
    public Optional<Category> getCategoryById(Long id) {
        return categoryDAO.findById(id);
    }
    
    public List<Category> getAllCategories(int page, int size) {
        return categoryDAO.findAll(page, size);
    }
    
    public long countCategories() {
        return categoryDAO.count();
    }
    
    public Category updateCategory(Long id, Category category) {
        if (!categoryDAO.existsById(id)) {
            throw new RuntimeException("Category not found with id: " + id);
        }
        category.setId(id);
        return categoryDAO.update(category);
    }
    
    public void deleteCategory(Long id) {
        if (!categoryDAO.existsById(id)) {
            throw new RuntimeException("Category not found with id: " + id);
        }
        categoryDAO.delete(id);
    }
}
