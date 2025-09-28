package com.eFaq.controller;

import java.util.List;
import java.util.Map;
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

import com.eFaq.entity.Department;
import com.eFaq.entity.QuetionsDTO;
import com.eFaq.service.DepartmentService;
import com.eFaq.utils.CustomResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/departments")
@CrossOrigin(origins = "*")
public class DepartmentController {

	@Autowired
	private DepartmentService departmentService;

	private static final Logger log = LoggerFactory.getLogger(DepartmentController.class);

	// Get department by ID
	@GetMapping("/{id}")
	public ResponseEntity<CustomResponse<Department>> getDepartmentById(@PathVariable Integer id)
	{
		try 
		{
			log.info("Fetching department by ID: {}", id);
			Optional<Department> department = departmentService.getDepartmentById(id);
			if (department.isPresent())
			{
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(),
						"Department retrieved successfully", department.get()));
			}
			else 
			{
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Department not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while fetching department by ID", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving department", null));
		}
	}

	// Get all departments with pagination
	@GetMapping
	public ResponseEntity<CustomResponse<Page<Department>>> getAllDepartments(
	        @RequestParam(value = "page", defaultValue = "0") int page,
	        @RequestParam(value = "size", defaultValue = "100") int size) 
	{
	    try 
	    {
	        log.info("Fetching all departments with page: {} and size: {}", page, size);
	        Pageable pageable = PageRequest.of(page, size);
	        Page<Department> departments = departmentService.getAllDepartments(pageable);
	        return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(), "Departments retrieved successfully", departments));
	    }
	    catch (Exception e) 
	    {
	        log.error("Error occurred while getting all departments", e);
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving departments", null));
	    }
	}


	// Search departments by name with pagination
	@GetMapping("/search")
	public ResponseEntity<CustomResponse<Page<Department>>> searchDepartments(@RequestParam String name,
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "10") int size) {
		try {
			log.info("Searching departments by name: {} with page: {} and size: {}", name, page, size);
			Pageable pageable = PageRequest.of(page, size);
			Page<Department> departments = departmentService.searchDepartments(name, pageable);
			if (departments.hasContent()) {
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(), "Departments found", departments));
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT)
						.body(new CustomResponse<>(HttpStatus.NO_CONTENT.value(), "No departments found", departments));
			}
		} catch (Exception e) {
			log.error("Error occurred while searching departments", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error searching departments", null));
		}
	}

	// Create a new department
	@PostMapping
	public ResponseEntity<CustomResponse<Department>> saveDepartment(@Valid @RequestBody Department department) {
		try {
			log.info("Attempting to create a new department");
			Department createdDepartment = departmentService.saveDepartment(department);
			return ResponseEntity.status(HttpStatus.CREATED).body(new CustomResponse<>(HttpStatus.CREATED.value(),
					"Department created successfully", createdDepartment));
		} catch (Exception e) {
			log.error("Error occurred while creating department", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error creating department", null));
		}
	}

	// Update an existing department
	@PutMapping("/{id}")
	public ResponseEntity<CustomResponse<Department>> updateDepartment(@PathVariable Integer id,
			@Valid @RequestBody Department department) {
		try {
			log.info("Attempting to update department with ID: {}", id);
			Optional<Department> updatedDepartment = departmentService.updateDepartment(id, department);
			if (updatedDepartment.isPresent()) {
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(), "Department updated successfully",
						updatedDepartment.get()));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Department not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while updating department", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error updating department", null));
		}
	}

	// Delete a department by ID
	@DeleteMapping("/{id}")
	public ResponseEntity<CustomResponse<Void>> deleteDepartment(@PathVariable Integer id) {
		try {
			log.info("Attempting to delete department with ID: {}", id);
			boolean isRemoved = departmentService.deleteDepartment(id);
			if (isRemoved) {
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), "Department deleted successfully", null));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Department not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while deleting department", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error deleting department", null));
		}
	}
	
	//@GetMapping("/Quetions/{id}")

	@GetMapping("/questions/{id}")
	public ResponseEntity<CustomResponse<Map<String, Object>>> getQuetions(@PathVariable Integer id)
	{
	    try
	    {
	        log.info("Fetching department with questions by ID: {}", id);
	        Map<String, Object> departmentData = departmentService.getDepartmentWithQuestions(id);

	        if (!departmentData.isEmpty())
	        {
	            return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(),
	                    "Questions retrieved successfully", departmentData));
	        }
	        else 
	        {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Questions not found", null));
	        }
	    }
	    catch (Exception e) 
	    {
	        log.error("Error occurred while fetching department with questions", e);
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(),
	                        "Error retrieving Questions", null));
	    }
	}

	
	
	
	
	
}
