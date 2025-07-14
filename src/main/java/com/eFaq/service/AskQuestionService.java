package com.eFaq.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.eFaq.entity.AskQuestion;
import com.eFaq.repository.AskQuestionRepository;

@Service
public class AskQuestionService {

	@Autowired
	private AskQuestionRepository askQuestionRepository;

	// Get all ask questions with pagination
	public Page<AskQuestion> getAllAskQuestions(Pageable pageable) {
		pageable = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), Sort.by(Sort.Order.desc("id")));
		return askQuestionRepository.findAll(pageable);
	}

	// Get ask question by ID
	public Optional<AskQuestion> getAskQuestionById(Integer id) {
		return askQuestionRepository.findById(id);
	}

	// Search ask questions by status with pagination
	public Page<AskQuestion> searchAskQuestions(String status, Pageable pageable) {
		return askQuestionRepository.findByStatusContainingIgnoreCase(status, pageable);
	}

	// Create a new ask question
	public AskQuestion saveAskQuestion(AskQuestion askQuestion) {
		return askQuestionRepository.save(askQuestion);
	}

	// Update an existing ask question
	public Optional<AskQuestion> updateAskQuestion(Integer id, AskQuestion askQuestion) {
		if (askQuestionRepository.existsById(id)) {
			askQuestion.setId(id);
			return Optional.of(askQuestionRepository.save(askQuestion));
		} else {
			return Optional.empty();
		}
	}

	// Delete an ask question by ID
	public boolean deleteAskQuestion(Integer id) {
		if (askQuestionRepository.existsById(id)) {
			askQuestionRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}
}
