package com.eFaq.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.eFaq.entity.ModulesMst;
import com.eFaq.repository.ModulesMstRepository;

@Service
public class ModulesMstService {

	@Autowired
	private ModulesMstRepository modulesMstRepository;

	// Get all modules with pagination
	public Page<ModulesMst> getAllModules(Pageable pageable) 
	{
		pageable = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), Sort.by(Sort.Order.desc("moduleId")));
		return modulesMstRepository.findAll(pageable);
	}

	// Get module by ID
	public Optional<ModulesMst> getModuleById(Long id) {
		return modulesMstRepository.findById(id);
	}

	// Search modules by name with pagination
	public Page<ModulesMst> searchModules(String name, Pageable pageable) {
		return modulesMstRepository.findByModuleNameContainingIgnoreCase(name, pageable);
	}

	// Create a new module
	public ModulesMst saveModule(ModulesMst module) {
		return modulesMstRepository.save(module);
	}

	// Update an existing module
	public Optional<ModulesMst> updateModule(Long id, ModulesMst module) {
		if (modulesMstRepository.existsById(id)) {
			module.setModuleId(id);
			return Optional.of(modulesMstRepository.save(module));
		} else {
			return Optional.empty();
		}
	}

	// Delete a module by ID
	public boolean deleteModule(Long id) {
		if (modulesMstRepository.existsById(id)) {
			modulesMstRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}
}
