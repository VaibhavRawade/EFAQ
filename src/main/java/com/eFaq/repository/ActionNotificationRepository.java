package com.eFaq.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.eFaq.entity.ActionNotification;

public interface ActionNotificationRepository extends JpaRepository<ActionNotification, Long> {

	//@Query("SELECT a FROM ActionNotification a WHERE LOWER(a.action) LIKE LOWER(CONCAT('%', :action, '%'))")

	Page<ActionNotification> findByActionContainingIgnoreCase(String action, Pageable pageable);

}
