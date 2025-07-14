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

import com.eFaq.entity.ActionNotification;
import com.eFaq.service.ActionNotificationService;
import com.eFaq.utils.CustomResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/action-notifications")
@CrossOrigin(origins = "*")
public class ActionNotificationController {

	@Autowired
	private ActionNotificationService actionNotificationService;

	private static final Logger log = LoggerFactory.getLogger(ActionNotificationController.class);

	// Get ActionNotification by ID
	@GetMapping("/{id}")
	public ResponseEntity<CustomResponse<ActionNotification>> getActionNotificationById(@PathVariable Long id) {
		try {
			log.info("Fetching action notification by ID: {}", id);
			Optional<ActionNotification> actionNotification = actionNotificationService.getActionNotificationById(id);
			if (actionNotification.isPresent()) {
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(),
						"Action Notification retrieved successfully", actionNotification.get()));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
						new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Action Notification not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while fetching action notification by ID", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving action notification", null));
		}
	}

	// Get all ActionNotifications with pagination
	@GetMapping
	public ResponseEntity<CustomResponse<Page<ActionNotification>>> getAllActionNotifications(
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "10") int size) {
		try {
			log.info("Fetching all action notifications with page: {} and size: {}", page, size);
			Pageable pageable = PageRequest.of(page, size);
			Page<ActionNotification> actionNotifications = actionNotificationService
					.getAllActionNotifications(pageable);
			return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(),
					"Action Notifications retrieved successfully", actionNotifications));
		} catch (Exception e) {
			log.error("Error occurred while getting all action notifications", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving action notifications", null));
		}
	}

	// Search ActionNotifications with pagination
	@GetMapping("/search")
	public ResponseEntity<CustomResponse<Page<ActionNotification>>> searchActionNotifications(
			@RequestParam(value = "title", defaultValue = "") String title,
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "10") int size) {
		try {
			log.info("Searching action notifications with title: '{}' on page: {} with size: {}", title, page, size);
			Pageable pageable = PageRequest.of(page, size);
			Page<ActionNotification> actionNotifications = actionNotificationService.searchActionNotifications(title,
					pageable);
			return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(), "Action Notifications search results",
					actionNotifications));
		} catch (Exception e) {
			log.error("Error occurred while searching action notifications", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error searching action notifications", null));
		}
	}

	// Create a new ActionNotification
	@PostMapping
	public ResponseEntity<CustomResponse<ActionNotification>> saveActionNotification(
			@Valid @RequestBody ActionNotification actionNotification) {
		try {
			log.info("Attempting to create a new action notification");
			ActionNotification createdActionNotification = actionNotificationService
					.saveActionNotification(actionNotification);
			return ResponseEntity.status(HttpStatus.CREATED).body(new CustomResponse<>(HttpStatus.CREATED.value(),
					"Action Notification created successfully", createdActionNotification));
		} catch (Exception e) {
			log.error("Error occurred while creating action notification", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error creating action notification", null));
		}
	}

	// Update an existing ActionNotification
	@PutMapping("/{id}")
	public ResponseEntity<CustomResponse<ActionNotification>> updateActionNotification(@PathVariable Long id,
			@Valid @RequestBody ActionNotification actionNotification) {
		try {
			log.info("Attempting to update action notification with ID: {}", id);
			Optional<ActionNotification> updatedActionNotification = actionNotificationService
					.updateActionNotification(id, actionNotification);
			if (updatedActionNotification.isPresent()) {
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(),
						"Action Notification updated successfully", updatedActionNotification.get()));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
						new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Action Notification not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while updating action notification", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error updating action notification", null));
		}
	}

	// Delete an ActionNotification by ID
	@DeleteMapping("/{id}")
	public ResponseEntity<CustomResponse<Void>> deleteActionNotification(@PathVariable Long id) {
		try {
			log.info("Attempting to delete action notification with ID: {}", id);
			boolean isRemoved = actionNotificationService.deleteActionNotification(id);
			if (isRemoved) {
				return ResponseEntity.ok(
						new CustomResponse<>(HttpStatus.OK.value(), "Action Notification deleted successfully", null));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
						new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Action Notification not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while deleting action notification", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error deleting action notification", null));
		}
	}
}
