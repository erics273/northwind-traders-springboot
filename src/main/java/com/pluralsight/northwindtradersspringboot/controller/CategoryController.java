package com.pluralsight.northwindtradersspringboot.controller;

import com.pluralsight.northwindtradersspringboot.model.Category;
import com.pluralsight.northwindtradersspringboot.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private CategoryService categoryService;

    public CategoryController(CategoryService categoryService){
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<Category> getAllCategories(){
        return categoryService.getAllCategories();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id){
        //return 404 if not found or return the entity if it's found
        return ResponseEntity.of(categoryService.getCategoryById(id));

        //what the above line is doing behind the scenes
//        Optional<Category> category = categoryService.getCategoryById(id);
//
//        if(category.isPresent()){
//            return ResponseEntity.ok().body(category.get());
//        }
//
//        return ResponseEntity.notFound().build();

    }


}
