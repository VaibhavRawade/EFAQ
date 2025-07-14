package com.eFaq.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eFaq.entity.ModulesMst;

@Repository
public interface ModulesMstRepository extends JpaRepository<ModulesMst, Long> {

	// Custom query method to search modules by name with pagination

	Page<ModulesMst> findByModuleNameContainingIgnoreCase(String name, Pageable pageable);
}
