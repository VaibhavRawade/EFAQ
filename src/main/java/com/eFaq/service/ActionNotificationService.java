package com.eFaq.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.eFaq.entity.ActionNotification;
import com.eFaq.repository.ActionNotificationRepository;

@Service
public class ActionNotificationService {

    @Autowired
    private ActionNotificationRepository actionNotificationRepository;

    // Get all action notifications with pagination
    public Page<ActionNotification> getAllActionNotifications(Pageable pageable) {
    	pageable = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), Sort.by(Sort.Order.desc("key")));
        return actionNotificationRepository.findAll(pageable);
    }

    // Get action notification by ID
    public Optional<ActionNotification> getActionNotificationById(Long id) {
        return actionNotificationRepository.findById(id);
    }

    // Search action notifications by title with pagination
    public Page<ActionNotification> searchActionNotifications(String title, Pageable pageable) {
        return actionNotificationRepository.findByActionContainingIgnoreCase(title, pageable);
    }

    // Create a new action notification
    public ActionNotification saveActionNotification(ActionNotification actionNotification) {
        return actionNotificationRepository.save(actionNotification);
    }

    // Update an existing action notification
    public Optional<ActionNotification> updateActionNotification(Long id, ActionNotification actionNotification) {
        if (actionNotificationRepository.existsById(id)) {
            actionNotification.setUserId(id);
            return Optional.of(actionNotificationRepository.save(actionNotification));
        } else {
            return Optional.empty();
        }
    }

    // Delete an action notification by ID
    public boolean deleteActionNotification(Long id) {
        if (actionNotificationRepository.existsById(id)) {
            actionNotificationRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}
