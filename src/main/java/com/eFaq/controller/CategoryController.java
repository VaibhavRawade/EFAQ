package com.eFaq.controller;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.eFaq.entity.Category;
import com.eFaq.service.CategoryService;
import com.eFaq.utils.CustomResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/categories-master")
@CrossOrigin(origins = "*")
public class CategoryController {

	@Autowired
	private CategoryService categoryService;

	private static final Logger log = LoggerFactory.getLogger(CategoryController.class);

	// Get category by ID
	@GetMapping("/{id}")
	public ResponseEntity<CustomResponse<Category>> getCategoryById(@PathVariable Long id) {
		try {
			log.info("Fetching category by ID: {}", id);
			Optional<Category> category = categoryService.getCategoryById(id);
			if (category.isPresent()) {
				return ResponseEntity.ok(
						new CustomResponse<>(HttpStatus.OK.value(), "Category retrieved successfully", category.get()));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Category not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while fetching category by ID", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving category", null));
		}
	}

	// Get all categories with pagination
	@GetMapping
	public ResponseEntity<CustomResponse<Page<Category>>> getAllCategories(
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "10") int size) {
		try {
			log.info("Fetching all categories with page: {} and size: {}", page, size);
			Pageable pageable = PageRequest.of(page, size);
			Page<Category> categories = categoryService.getAllCategories(pageable);
			return ResponseEntity
					.ok(new CustomResponse<>(HttpStatus.OK.value(), "Categories retrieved successfully", categories));
		} catch (Exception e) {
			log.error("Error occurred while getting all categories", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving categories", null));
		}
	}

	// Search categories by name with pagination
	@GetMapping("/search")
	public ResponseEntity<CustomResponse<Page<Category>>> searchCategories(@RequestParam String name,
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "10") int size) {
		try {
			log.info("Searching categories by name: {} with page: {} and size: {}", name, page, size);
			Pageable pageable = PageRequest.of(page, size);
			Page<Category> categories = categoryService.searchCategories(name, pageable);
			if (categories.hasContent()) {
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(), "Categories found", categories));
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT)
						.body(new CustomResponse<>(HttpStatus.NO_CONTENT.value(), "No categories found", categories));
			}
		} catch (Exception e) {
			log.error("Error occurred while searching categories", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error searching categories", null));
		}
	}

	// Create a new category
	@PostMapping
	public ResponseEntity<CustomResponse<Category>> saveCategory(@Valid @RequestBody Category category) {
		try {
			log.info("Attempting to create a new category");
			Category createdCategory = categoryService.saveCategory(category);
			return ResponseEntity.status(HttpStatus.CREATED).body(
					new CustomResponse<>(HttpStatus.CREATED.value(), "Category created successfully", createdCategory));
		} catch (Exception e) {
			log.error("Error occurred while creating category", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error creating category", null));
		}
	}

	// Update an existing category
	@PutMapping("/{id}")
	public ResponseEntity<CustomResponse<Category>> updateCategory(@PathVariable Long id,
			@Valid @RequestBody Category category) {
		try {
			log.info("Attempting to update category with ID: {}", id);
			Optional<Category> updatedCategory = categoryService.updateCategory(id, category);
			if (updatedCategory.isPresent()) {
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(), "Category updated successfully",
						updatedCategory.get()));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Category not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while updating category", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error updating category", null));
		}
	}

	// Delete a category by ID
	@DeleteMapping("/{id}")
	public ResponseEntity<CustomResponse<Void>> deleteCategory(@PathVariable Long id) {
		try {
			log.info("Attempting to delete category with ID: {}", id);
			boolean isRemoved = categoryService.deleteCategory(id);
			if (isRemoved) {
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), "Category deleted successfully", null));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Category not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while deleting category", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error deleting category", null));
		}
	}
}
