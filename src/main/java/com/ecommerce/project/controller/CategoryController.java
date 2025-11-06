package com.ecommerce.project.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.ecommerce.project.iService.CategoryService;
import com.ecommerce.project.model.Category;

import jakarta.validation.Valid;

//@RequestMapping("/api")->Whole end points in this controller class has this part of url as cmmon so no need to mention specifically at every End Point
@RestController
public class CategoryController {
	
	@Autowired
	private CategoryService categoryService;
	
	//public CategoryController(CategoryService categoryService) {
		//this.categoryService = categoryService;
	//}
	
	//@GetMapping("/api/public/categories")
	@RequestMapping(value = "/api/public/categories", method = RequestMethod.GET)
	public ResponseEntity<List<Category>> getAllCategories(){
		List<Category> categories = categoryService.getAllCategories();
		return new ResponseEntity<>(categories, HttpStatus.OK);
	}
	
	@PostMapping("/api/public/categories")
	public ResponseEntity<Category> createCategory(@Valid @RequestBody Category category) {
		Category savedCategory = categoryService.createCategory(category);
		return new ResponseEntity<>(savedCategory, HttpStatus.CREATED);
	}
	
	@DeleteMapping("/api/admin/categories/{categoryId}")
	public ResponseEntity<String> deleteCategory(@PathVariable Long categoryId) {
		try {
			String status = categoryService.deleteCategory(categoryId);
			//return new ResponseEntity<>(status, HttpStatus.OK);
			//return ResponseEntity.ok(status);
			return ResponseEntity.status(HttpStatus.OK).body(status);
		}
		catch(ResponseStatusException e) {
			return new ResponseEntity<>(e.getReason(), e.getStatusCode());
		}
	}
	
	@PutMapping("/api/public/categories/{categoryId}")
	public ResponseEntity<String> updateCategory(@RequestBody Category category, 
												@PathVariable Long categoryId){
		try {
			Category savedCategory = categoryService.updateCategory(category, categoryId);
			return new ResponseEntity<>("Category with category id : " + savedCategory.getCategoryId() + ", categoryName :" + savedCategory.getCategoryName(), HttpStatus.OK);
			
		}
		catch(ResponseStatusException e){
			return new ResponseEntity<>(e.getReason(), e.getStatusCode());
		}
	}
}
