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

import com.eFaq.entity.ModulesMst;
import com.eFaq.service.ModulesMstService;
import com.eFaq.utils.CustomResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/modules-master")
@CrossOrigin(origins = "*")
public class ModulesMstController {

	@Autowired
	private ModulesMstService modulesMstService;

	private static final Logger log = LoggerFactory.getLogger(ModulesMstController.class);

	// Get module by ID
	@GetMapping("/{id}")
	public ResponseEntity<CustomResponse<ModulesMst>> getModuleById(@PathVariable Long id) {
		try {
			log.info("Fetching module by ID: {}", id);
			Optional<ModulesMst> module = modulesMstService.getModuleById(id);
			if (module.isPresent()) {
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), "Module retrieved successfully", module.get()));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Module not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while fetching module by ID", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving module", null));
		}
	}

	// Get all modules with pagination
	@GetMapping
	public ResponseEntity<CustomResponse<Page<ModulesMst>>> getAllModules(
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "10") int size) {
		try {
			log.info("Fetching all modules with page: {} and size: {}", page, size);
			Pageable pageable = PageRequest.of(page, size);
			Page<ModulesMst> modules = modulesMstService.getAllModules(pageable);
			return ResponseEntity
					.ok(new CustomResponse<>(HttpStatus.OK.value(), "Modules retrieved successfully", modules));
		} catch (Exception e) {
			log.error("Error occurred while getting all modules", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving modules", null));
		}
	}

	// Search modules by name with pagination
	@GetMapping("/search")
	public ResponseEntity<CustomResponse<Page<ModulesMst>>> searchModules(@RequestParam String name,
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "10") int size) {
		try {
			log.info("Searching modules by name: {} with page: {} and size: {}", name, page, size);
			Pageable pageable = PageRequest.of(page, size);
			Page<ModulesMst> modules = modulesMstService.searchModules(name, pageable);
			if (modules.hasContent()) {
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(), "Modules found", modules));
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT)
						.body(new CustomResponse<>(HttpStatus.NO_CONTENT.value(), "No modules found", modules));
			}
		} catch (Exception e) {
			log.error("Error occurred while searching modules", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error searching modules", null));
		}
	}

	// Create a new module
	@PostMapping
	public ResponseEntity<CustomResponse<ModulesMst>> saveModule(@Valid @RequestBody ModulesMst module) {
		try {
			log.info("Attempting to create a new module");
			ModulesMst createdModule = modulesMstService.saveModule(module);
			return ResponseEntity.status(HttpStatus.CREATED).body(
					new CustomResponse<>(HttpStatus.CREATED.value(), "Module created successfully", createdModule));
		} catch (Exception e) {
			log.error("Error occurred while creating module", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error creating module", null));
		}
	}

	// Update an existing module
	@PutMapping("/{id}")
	public ResponseEntity<CustomResponse<ModulesMst>> updateModule(@PathVariable Long id,
			@Valid @RequestBody ModulesMst module) {
		try {
			log.info("Attempting to update module with ID: {}", id);
			Optional<ModulesMst> updatedModule = modulesMstService.updateModule(id, module);
			if (updatedModule.isPresent()) {
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(), "Module updated successfully",
						updatedModule.get()));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Module not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while updating module", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error updating module", null));
		}
	}

	// Delete a module by ID
	@DeleteMapping("/{id}")
	public ResponseEntity<CustomResponse<Void>> deleteModule(@PathVariable Long id) {
		try {
			log.info("Attempting to delete module with ID: {}", id);
			boolean isRemoved = modulesMstService.deleteModule(id);
			if (isRemoved) {
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), "Module deleted successfully", null));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Module not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while deleting module", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error deleting module", null));
		}
	}
}
