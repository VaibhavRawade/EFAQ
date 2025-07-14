package com.eFaq.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.eFaq.entity.Category;
import com.eFaq.repository.CategoryRepository;

@Service
public class CategoryService {

	@Autowired
	private CategoryRepository categoryRepository;

	// Get all categories with pagination
	public Page<Category> getAllCategories(Pageable pageable) {
		return categoryRepository.findAll(pageable);
	}

	// Get category by ID
	public Optional<Category> getCategoryById(Long id) {
		return categoryRepository.findById(id);
	}

	// Search categories by name with pagination
	public Page<Category> searchCategories(String name, Pageable pageable) {
		return categoryRepository.findByNameContainingIgnoreCase(name, pageable);
	}

	// Create a new category
	public Category saveCategory(Category category) {
		return categoryRepository.save(category);
	}

	// Update an existing category
	public Optional<Category> updateCategory(Long id, Category category) {
		if (categoryRepository.existsById(id)) {
			category.setId(id);
			return Optional.of(categoryRepository.save(category));
		} else {
			return Optional.empty();
		}
	}

	// Delete a category by ID
	public boolean deleteCategory(Long id) {
		if (categoryRepository.existsById(id)) {
			categoryRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}
}
