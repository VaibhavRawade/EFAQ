package com.eFaq.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.eFaq.entity.Role;
import com.eFaq.repository.RoleRepository;

@Service
public class RoleService {

	@Autowired
	private RoleRepository roleRepository;

	public Page<Role> getAllRoles(Pageable pageable) {
	    Pageable sortedPageable = PageRequest.of(
	        pageable.getPageNumber(), 
	        pageable.getPageSize(), 
	        Sort.by(Sort.Order.desc("roleId")) // Ensure correct case matching entity field
	    );
	    return roleRepository.findAll(sortedPageable);
	}

	// Get role by ID
	public Optional<Role> getRoleById(Integer id) {
		return roleRepository.findById(id);
	}

	// Search roles by name with pagination
	public Page<Role> searchRoles(String name, Pageable pageable) {
		return roleRepository.findByRoleNameContainingIgnoreCase(name, pageable);
	}

	// Create a new role
	public Role saveRole(Role role) {
		return roleRepository.save(role);
	}

	// Update an existing role
	public Optional<Role> updateRole(Integer id, Role role) {
		if (roleRepository.existsById(id)) {
			role.setRoleId(id);
			return Optional.of(roleRepository.save(role));
		} else {
			return Optional.empty();
		}
	}

	// Delete a role by ID
	public boolean deleteRole(Integer id) {
		if (roleRepository.existsById(id)) {
			roleRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}
}
