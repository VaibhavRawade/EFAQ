package com.eFaq.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eFaq.entity.AskQuestion;

@Repository
public interface AskQuestionRepository extends JpaRepository<AskQuestion, Integer> {
	Page<AskQuestion> findByStatusContainingIgnoreCase(String status, Pageable pageable);
}
