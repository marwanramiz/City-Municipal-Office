package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

@Service
public class CategoryService {
    private final CategoryRepo repo;
    public CategoryService(CategoryRepo repo){
        this.repo=repo;
    }

    public Category storeCategory(Category category){
        return repo.save(category);
    }

    public List<Category> getAllCategories(){
        return repo.findAll();
    }
    public Category getCategoryById(Long id){
        return repo.findById(id).orElse(null);
    }

}
