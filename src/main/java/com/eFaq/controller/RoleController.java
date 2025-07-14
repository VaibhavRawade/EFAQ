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

import com.eFaq.entity.Role;
import com.eFaq.service.RoleService;
import com.eFaq.utils.CustomResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/roles")
@CrossOrigin(origins = "*")
public class RoleController {

	@Autowired
	private RoleService roleService;

	private static final Logger log = LoggerFactory.getLogger(RoleController.class);

	// Get role by ID
	@GetMapping("/{id}")
	public ResponseEntity<CustomResponse<Role>> getRoleById(@PathVariable Integer id) {
		try {
			log.info("Fetching role by ID: {}", id);
			Optional<Role> role = roleService.getRoleById(id);
			if (role.isPresent()) {
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), "Role retrieved successfully", role.get()));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Role not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while fetching role by ID", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving role", null));
		}
	}

	// Get all roles with pagination
	@GetMapping
	public ResponseEntity<CustomResponse<Page<Role>>> getAllRoles(@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "10") int size)
	{
		try
		{
			log.info("Fetching all roles with page: {} and size: {}", page, size);
			Pageable pageable = PageRequest.of(page, size);
			Page<Role> roles = roleService.getAllRoles(pageable);
			return ResponseEntity
					.ok(new CustomResponse<>(HttpStatus.OK.value(), "Roles retrieved successfully", roles));
		} 
		catch (Exception e)
		{
			log.error("Error occurred while getting all roles", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving roles", null));
		}
	}

	// Search roles by name with pagination
	@GetMapping("/search")
	public ResponseEntity<CustomResponse<Page<Role>>> searchRoles(@RequestParam String name,
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "10") int size) {
		try {
			log.info("Searching roles by name: {} with page: {} and size: {}", name, page, size);
			Pageable pageable = PageRequest.of(page, size);
			Page<Role> roles = roleService.searchRoles(name, pageable);
			if (roles.hasContent()) {
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(), "Roles found", roles));
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT)
						.body(new CustomResponse<>(HttpStatus.NO_CONTENT.value(), "No roles found", roles));
			}
		} catch (Exception e) {
			log.error("Error occurred while searching roles", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error searching roles", null));
		}
	}

	// Create a new role
	@PostMapping
	public ResponseEntity<CustomResponse<Role>> saveRole(@Valid @RequestBody Role role)
	{
		try 
		{
			log.info("Attempting to create a new role");
			Role createdRole = roleService.saveRole(role);
			return ResponseEntity.status(HttpStatus.CREATED)
					.body(new CustomResponse<>(HttpStatus.CREATED.value(), "Role created successfully", createdRole));
		} 
		catch (Exception e) 
		{
			log.error("Error occurred while creating role", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error creating role", null));
		}
	}

	// Update an existing role
	@PutMapping("/{id}")
	public ResponseEntity<CustomResponse<Role>> updateRole(@PathVariable Integer id, @Valid @RequestBody Role role) {
		try {
			log.info("Attempting to update role with ID: {}", id);
			Optional<Role> updatedRole = roleService.updateRole(id, role);
			if (updatedRole.isPresent()) {
				return ResponseEntity.ok(
						new CustomResponse<>(HttpStatus.OK.value(), "Role updated successfully", updatedRole.get()));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Role not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while updating role", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error updating role", null));
		}
	}

	// Delete a role by ID
	@DeleteMapping("/{id}")
	public ResponseEntity<CustomResponse<Void>> deleteRole(@PathVariable Integer id) {
		try {
			log.info("Attempting to delete role with ID: {}", id);
			boolean isRemoved = roleService.deleteRole(id);
			if (isRemoved) {
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), "Role deleted successfully", null));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Role not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while deleting role", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error deleting role", null));
		}
	}
}
