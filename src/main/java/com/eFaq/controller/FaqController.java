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

import com.eFaq.entity.Faq;
import com.eFaq.service.FaqService;
import com.eFaq.utils.CustomResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/faqs")
@CrossOrigin(origins = "*")
public class FaqController {

	@Autowired
	private FaqService faqService;

	private static final Logger log = LoggerFactory.getLogger(FaqController.class);

	// Get FAQ by ID
	@GetMapping("/{id}")
	public ResponseEntity<CustomResponse<Faq>> getFaqById(@PathVariable Long id) {
		try {
			log.info("Fetching FAQ by ID: {}", id);
			Optional<Faq> faq = faqService.getFaqById(id);
			if (faq.isPresent()) {
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), "FAQ retrieved successfully", faq.get()));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "FAQ not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while fetching FAQ by ID", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving FAQ", null));
		}
	}

	// Get all FAQs with pagination
	@GetMapping
	public ResponseEntity<CustomResponse<Page<Faq>>> getAllFaqs(
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "10") int size) {
		try {
			log.info("Fetching all FAQs with page: {} and size: {}", page, size);
			Pageable pageable = PageRequest.of(page, size);
			Page<Faq> faqPage = faqService.getAllFaqs(pageable);
			return ResponseEntity
					.ok(new CustomResponse<>(HttpStatus.OK.value(), "FAQs retrieved successfully", faqPage));
		} catch (Exception e) {
			log.error("Error occurred while getting all FAQs", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving FAQs", null));
		}
	}

	// Search FAQs
	@GetMapping("/search")
	public ResponseEntity<CustomResponse<Page<Faq>>> searchFaqs(
			@RequestParam(value = "departmentId", required = false) Integer departmentId,
			@RequestParam(value = "categoryId", required = false) Integer categoryId,
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "10") int size) {
		try {
			log.info("Searching FAQs with departmentId: {} and categoryId: {} with page: {} and size: {}", departmentId,
					categoryId, page, size);
			Pageable pageable = PageRequest.of(page, size);
			Page<Faq> faqPage = faqService.searchFaqs(departmentId, categoryId, pageable);
			if (faqPage.hasContent()) {
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(), "FAQs found", faqPage));
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT)
						.body(new CustomResponse<>(HttpStatus.NO_CONTENT.value(), "No FAQs found", faqPage));
			}
		} catch (Exception e) {
			log.error("Error occurred while searching FAQs", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error searching FAQs", null));
		}
	}

	// Create a new FAQ
	@PostMapping
	public ResponseEntity<CustomResponse<Faq>> saveFaq(@Valid @RequestBody Faq faq) {
		try {
			log.info("Attempting to create new FAQ");
			Faq createdFaq = faqService.saveFaq(faq);
			return ResponseEntity.status(HttpStatus.CREATED)
					.body(new CustomResponse<>(HttpStatus.CREATED.value(), "FAQ created successfully", createdFaq));
		} catch (Exception e) {
			log.error("Error occurred while creating FAQ", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error creating FAQ", null));
		}
	}

	// Update existing FAQ
	@PutMapping("/{id}")
	public ResponseEntity<CustomResponse<Faq>> updateFaq(@PathVariable Long id, @Valid @RequestBody Faq faq) {
		try {
			log.info("Attempting to update FAQ with ID: {}", id);
			Optional<Faq> updatedFaq = faqService.updateFaq(id, faq);
			if (updatedFaq.isPresent()) {
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), "FAQ updated successfully", updatedFaq.get()));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "FAQ not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while updating FAQ", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error updating FAQ", null));
		}
	}

	// Delete FAQ by ID
	@DeleteMapping("/{id}")
	public ResponseEntity<CustomResponse<Void>> deleteFaq(@PathVariable Long id) {
		try {
			log.info("Attempting to delete FAQ with ID: {}", id);
			boolean isRemoved = faqService.deleteFaq(id);
			if (isRemoved) {
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(), "FAQ deleted successfully", null));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "FAQ not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while deleting FAQ", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error deleting FAQ", null));
		}
	}
}
