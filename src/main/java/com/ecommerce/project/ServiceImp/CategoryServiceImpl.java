package com.ecommerce.project.ServiceImp;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ecommerce.project.Repository.categoryRepository;
import com.ecommerce.project.exceptions.APIException;
import com.ecommerce.project.exceptions.ResourceNotFoundException;
import com.ecommerce.project.iService.CategoryService;
import com.ecommerce.project.model.Category;

@Service
public class CategoryServiceImpl implements CategoryService{
	//private List<Category> categories = new ArrayList<>();
	//private Long nextId = 1L;
	
	@Autowired
	private categoryRepository catRepo;
	
	@Override
	public List<Category> getAllCategories(){
		List<Category>  categories = catRepo.findAll();
		if(categories.size()==0) {
			throw new APIException("Neither category found nor created till now");
		}
		//return catRepo.findAll();
		return categories;
	}
	
	@Override
	public Category createCategory(Category category) {
		Category savedCategory = catRepo.findByCategoryName(category.getCategoryName());
		if(savedCategory!=null) {
			throw new APIException("Category with the name " + category.getCategoryName() + " already exists!!");
		}
		return catRepo.save(category);
	}

	@Override
	public String deleteCategory(Long categoryId) {
		/*
		 * List<Category> categories = catRepo.findAll();
		Category category = categories.stream()
				.filter(c -> c.getCategoryId().equals(categoryId))
				.findFirst()
				.orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found"));
		
		if(category == null) {
			return "Category not found";
		}
		catRepo.delete(category);
		return "category with categoryId: " + categoryId + "deleted successfully";
		 */
		Category category = catRepo.findById(categoryId)
				.orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId", categoryId));
		catRepo.delete(category);
		return "category with categoryID: " + categoryId + "deleted successfully";
	}

	@Override
	public Category updateCategory(Category category, Long categoryId) {
		
		/*
		 * // ✅ Use findById directly
        Category existingCategory = catRepo.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found"));

		 */
		//List<Category> categories = catRepo.findAll();
		/*Optional<Category> optionalCategory = categories.stream()
		.filter(c->c.getCategoryId().equals(categoryId))
		.findFirst();*/
		
		Optional<Category> savedCategoryOptional = catRepo.findById(categoryId);
		Category savedCategory = savedCategoryOptional
				.orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId", categoryId));
		category.setCategoryId(categoryId);
		savedCategory = catRepo.save(category);
		return savedCategory;
		
		/*if(savedCategoryOptional.isPresent()) {
			Category existingCategory = savedCategoryOptional.get();
			existingCategory.setCategoryName(category.getCategoryName());
			Category savedCategory1 = catRepo.save(existingCategory);
			return savedCategory1;
		}
		else {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found");
		}*/
	}
}
