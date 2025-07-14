package com.eFaq.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.eFaq.entity.AccessRights;
import com.eFaq.repository.AccessRightsRepository;

@Service
public class AccessRightsService {

	@Autowired
	private AccessRightsRepository accessRightsRepository;

	// Get all access rights with pagination
	public Page<AccessRights> getAllAccessRights(Pageable pageable) {
		pageable = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), Sort.by(Sort.Order.desc("accessRightId")));
		return accessRightsRepository.findAll(pageable);
	}

	// Get access rights by ID
	public Optional<AccessRights> getAccessRightsById(Integer id) {
		return accessRightsRepository.findById(id);
	}

	// Search access rights by moduleId and userId with pagination
	public Page<AccessRights> searchAccessRights(Integer moduleId, Integer userId, Pageable pageable) {
		if (moduleId != null && userId != null) {
			return accessRightsRepository.findByModuleIdAndUserId(moduleId, userId, pageable);
		} else if (moduleId != null) {
			return accessRightsRepository.findByModuleId(moduleId, pageable);
		} else if (userId != null) {
			return accessRightsRepository.findByUserId(userId, pageable);
		} else {
			return accessRightsRepository.findAll(pageable); // Default behavior
		}
	}

	// Create a new access right
	public AccessRights saveAccessRights(AccessRights accessRights) {
		return accessRightsRepository.save(accessRights);
	}

	// Update existing access rights
	public Optional<AccessRights> updateAccessRights(Integer id, AccessRights accessRights) {
		if (accessRightsRepository.existsById(id)) {
			accessRights.setUserId(id);
			return Optional.of(accessRightsRepository.save(accessRights));
		} else {
			return Optional.empty();
		}
	}

	// Delete access rights by ID
	public boolean deleteAccessRights(Integer id) {
		if (accessRightsRepository.existsById(id)) {
			accessRightsRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}
}
