package com.eFaq.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.eFaq.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
	@Query("SELECT c FROM Category c WHERE c.isDeleted = false AND (LOWER(c.nameEnglish) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(c.nameMarathi) LIKE LOWER(CONCAT('%', :searchTerm, '%')))")
	Page<Category> findByNameContainingIgnoreCase(String searchTerm, Pageable pageable);

}
