package com.ecommerce.project.iService;

import java.util.List;

import com.ecommerce.project.model.Category;

public interface CategoryService {

	List<Category> getAllCategories();

	Category createCategory(Category category);
	
	String deleteCategory(Long categoryId);

	Category updateCategory(Category category, Long categoryId);

}
