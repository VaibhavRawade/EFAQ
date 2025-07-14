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

import com.eFaq.entity.AccessRights;
import com.eFaq.service.AccessRightsService;
import com.eFaq.utils.CustomResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/access-rights")
@CrossOrigin(origins = "*")
public class AccessRightsController {

	@Autowired
	private AccessRightsService accessRightsService;

	private static final Logger log = LoggerFactory.getLogger(AccessRightsController.class);

	// Get access rights by ID
	@GetMapping("/{id}")
	public ResponseEntity<CustomResponse<AccessRights>> getAccessRightsById(@PathVariable Integer id) {
		try {
			log.info("Fetching access rights by ID: {}", id);
			Optional<AccessRights> accessRights = accessRightsService.getAccessRightsById(id);
			if (accessRights.isPresent()) {
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(),
						"Access rights retrieved successfully", accessRights.get()));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Access rights not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while fetching access rights by ID", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving access rights", null));
		}
	}

	// Get all access rights with pagination
	@GetMapping
	public ResponseEntity<CustomResponse<Page<AccessRights>>> getAllAccessRights(
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "10") int size) {
		try {
			log.info("Fetching all access rights with page: {} and size: {}", page, size);
			Pageable pageable = PageRequest.of(page, size);
			Page<AccessRights> accessRightsPage = accessRightsService.getAllAccessRights(pageable);
			return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(), "Access rights retrieved successfully",
					accessRightsPage));
		} catch (Exception e) {
			log.error("Error occurred while getting all access rights", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving access rights", null));
		}
	}

	@GetMapping("/search")
	public ResponseEntity<CustomResponse<Page<AccessRights>>> searchAccessRights(
			@RequestParam(value = "moduleId", required = false) Integer moduleId,
			@RequestParam(value = "userId", required = false) Integer userId,
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "10") int size) {
		try {
			log.info("Searching access rights with moduleId: {} and userId: {} with page: {} and size: {}", moduleId,
					userId, page, size);
			Pageable pageable = PageRequest.of(page, size);
			Page<AccessRights> accessRightsPage = accessRightsService.searchAccessRights(moduleId, userId, pageable);
			if (accessRightsPage.hasContent()) {
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), "Access rights found", accessRightsPage));
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new CustomResponse<>(
						HttpStatus.NO_CONTENT.value(), "No access rights found", accessRightsPage));
			}
		} catch (Exception e) {
			log.error("Error occurred while searching access rights", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error searching access rights", null));
		}
	}

	// Create a new access right
	@PostMapping
	public ResponseEntity<CustomResponse<AccessRights>> saveAccessRights(
			@Valid @RequestBody AccessRights accessRights) {
		try {
			log.info("Attempting to create new access rights");
			AccessRights createdAccessRights = accessRightsService.saveAccessRights(accessRights);
			return ResponseEntity.status(HttpStatus.CREATED).body(new CustomResponse<>(HttpStatus.CREATED.value(),
					"Access rights created successfully", createdAccessRights));
		} catch (Exception e) {
			log.error("Error occurred while creating access rights", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error creating access rights", null));
		}
	}

	// Update existing access rights
	@PutMapping("/{id}")
	public ResponseEntity<CustomResponse<AccessRights>> updateAccessRights(@PathVariable Integer id,
			@Valid @RequestBody AccessRights accessRights) {
		try {
			log.info("Attempting to update access rights with ID: {}", id);
			Optional<AccessRights> updatedAccessRights = accessRightsService.updateAccessRights(id, accessRights);
			if (updatedAccessRights.isPresent()) {
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(),
						"Access rights updated successfully", updatedAccessRights.get()));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Access rights not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while updating access rights", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error updating access rights", null));
		}
	}

	// Delete access rights by ID
	@DeleteMapping("/{id}")
	public ResponseEntity<CustomResponse<Void>> deleteAccessRights(@PathVariable Integer id) {
		try {
			log.info("Attempting to delete access rights with ID: {}", id);
			boolean isRemoved = accessRightsService.deleteAccessRights(id);
			if (isRemoved) {
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), "Access rights deleted successfully", null));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Access rights not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while deleting access rights", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error deleting access rights", null));
		}
	}
}
