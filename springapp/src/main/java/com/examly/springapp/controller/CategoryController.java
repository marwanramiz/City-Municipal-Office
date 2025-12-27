package com.examly.springapp.controller;



import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Category;
import com.examly.springapp.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    private final CategoryService categoryService;
    public CategoryController(CategoryService categoryService){
        this.categoryService=categoryService;
    }

    @PostMapping
    public ResponseEntity<Category>addCategory(@RequestBody Category category){
        try{
        Category savedCategory = categoryService.storeCategory(category);
        return ResponseEntity.status(201).body(savedCategory);
        }
        catch(Exception e){
            return ResponseEntity.status(404).build();
        }
    }
    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories(){
        try {
            List<Category> categories = categoryService.getAllCategories();
            return ResponseEntity.status(200).body(categories);
        } catch (Exception e) {
            return ResponseEntity.status(404).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id){
        Category categoryy = categoryService.getCategoryById(id);
        if(categoryy != null){
            return ResponseEntity.status(200).body(categoryy);
        }
        else{
            return ResponseEntity.status(404).build();
        }
    }
}
