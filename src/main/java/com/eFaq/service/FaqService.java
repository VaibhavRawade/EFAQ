package com.eFaq.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.eFaq.entity.Faq;
import com.eFaq.repository.FaqRepository;

@Service
public class FaqService {

	@Autowired
	private FaqRepository faqRepository;

	// Get all FAQs with pagination
	public Page<Faq> getAllFaqs(Pageable pageable) 
	{
		pageable = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), Sort.by(Sort.Order.desc("faqId")));
		return faqRepository.findAll(pageable);
	}

	// Get FAQ by ID
	public Optional<Faq> getFaqById(Long id) {
		return faqRepository.findById(id);
	}

	// Search FAQs by departmentId and categoryId with pagination
	public Page<Faq> searchFaqs(Integer departmentId, Integer categoryId, Pageable pageable) {
		if (departmentId != null && categoryId != null) {
			return faqRepository.findByDepartmentIdAndCategoryId(departmentId, categoryId, pageable);
		} else if (departmentId != null) {
			return faqRepository.findByDepartmentId(departmentId, pageable);
		} else if (categoryId != null) {
			return faqRepository.findByCategoryId(categoryId, pageable);
		} else {
			return faqRepository.findAll(pageable); // Default behavior
		}
	}

	// Create a new FAQ
	public Faq saveFaq(Faq faq) {
		return faqRepository.save(faq);
	}

	// Update existing FAQ
	public Optional<Faq> updateFaq(Long id, Faq faq) {
		if (faqRepository.existsById(id)) {
			faq.setFaqId(id); // Set the ID to ensure it updates the correct record
			return Optional.of(faqRepository.save(faq));
		} else {
			return Optional.empty();
		}
	}

	// Delete FAQ by ID
	public boolean deleteFaq(Long id) {
		if (faqRepository.existsById(id)) {
			faqRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}
}
