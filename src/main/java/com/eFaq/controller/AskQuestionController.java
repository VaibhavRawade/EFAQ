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

import com.eFaq.entity.AskQuestion;
import com.eFaq.service.AskQuestionService;
import com.eFaq.utils.CustomResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/ask-questions")
@CrossOrigin(origins = "*")
public class AskQuestionController {

	@Autowired
	private AskQuestionService askQuestionService;

	private static final Logger log = LoggerFactory.getLogger(AskQuestionController.class);

	// Get ask question by ID
	@GetMapping("/{id}")
	public ResponseEntity<CustomResponse<AskQuestion>> getAskQuestionById(@PathVariable Integer id) {
		try {
			log.info("Fetching ask question by ID: {}", id);
			Optional<AskQuestion> askQuestion = askQuestionService.getAskQuestionById(id);
			if (askQuestion.isPresent()) {
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(),
						"Ask question retrieved successfully", askQuestion.get()));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Ask question not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while fetching ask question by ID", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving ask question", null));
		}
	}

	// Get all ask questions with pagination
	@GetMapping
	public ResponseEntity<CustomResponse<Page<AskQuestion>>> getAllAskQuestions(
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "10") int size) {
		try {
			log.info("Fetching all ask questions with page: {} and size: {}", page, size);
			Pageable pageable = PageRequest.of(page, size);
			Page<AskQuestion> askQuestions = askQuestionService.getAllAskQuestions(pageable);
			return ResponseEntity.ok(
					new CustomResponse<>(HttpStatus.OK.value(), "Ask questions retrieved successfully", askQuestions));
		} catch (Exception e) {
			log.error("Error occurred while getting all ask questions", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving ask questions", null));
		}
	}

	// Search ask questions by status with pagination
	@GetMapping("/search")
	public ResponseEntity<CustomResponse<Page<AskQuestion>>> searchAskQuestions(@RequestParam String status,
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "10") int size) {
		try {
			log.info("Searching ask questions by status: {} with page: {} and size: {}", status, page, size);
			Pageable pageable = PageRequest.of(page, size);
			Page<AskQuestion> askQuestions = askQuestionService.searchAskQuestions(status, pageable);
			if (askQuestions.hasContent()) {
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), "Ask questions found", askQuestions));
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
						new CustomResponse<>(HttpStatus.NO_CONTENT.value(), "No ask questions found", askQuestions));
			}
		} catch (Exception e) {
			log.error("Error occurred while searching ask questions", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error searching ask questions", null));
		}
	}

	// Create a new ask question
	@PostMapping
	public ResponseEntity<CustomResponse<AskQuestion>> saveAskQuestion(@Valid @RequestBody AskQuestion askQuestion) {
		try {
			log.info("Attempting to create a new ask question");
			AskQuestion createdAskQuestion = askQuestionService.saveAskQuestion(askQuestion);
			return ResponseEntity.status(HttpStatus.CREATED).body(new CustomResponse<>(HttpStatus.CREATED.value(),
					"Ask question created successfully", createdAskQuestion));
		} catch (Exception e) {
			log.error("Error occurred while creating ask question", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error creating ask question", null));
		}
	}

	// Update an existing ask question
	@PutMapping("/{id}")
	public ResponseEntity<CustomResponse<AskQuestion>> updateAskQuestion(@PathVariable Integer id,
			@Valid @RequestBody AskQuestion askQuestion) {
		try {
			log.info("Attempting to update ask question with ID: {}", id);
			Optional<AskQuestion> updatedAskQuestion = askQuestionService.updateAskQuestion(id, askQuestion);
			if (updatedAskQuestion.isPresent()) {
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(),
						"Ask question updated successfully", updatedAskQuestion.get()));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Ask question not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while updating ask question", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error updating ask question", null));
		}
	}

	// Delete an ask question by ID
	@DeleteMapping("/{id}")
	public ResponseEntity<CustomResponse<Void>> deleteAskQuestion(@PathVariable Integer id) {
		try {
			log.info("Attempting to delete ask question with ID: {}", id);
			boolean isRemoved = askQuestionService.deleteAskQuestion(id);
			if (isRemoved) {
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), "Ask question deleted successfully", null));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Ask question not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while deleting ask question", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error deleting ask question", null));
		}
	}
}
