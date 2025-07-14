package com.eFaq.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.eFaq.entity.RoleMenu;
import com.eFaq.repository.RoleMenuRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class RoleMenuService {

	@Autowired
	private RoleMenuRepository roleMenuRepository;

	public Page<RoleMenu> getAllRoleMenu(PageRequest pageable) {
		return roleMenuRepository.findAll(pageable);
	}

	public Optional<RoleMenu> findById(Long id) {
		return roleMenuRepository.findById(id);
	}

	public void deleteById(Long id) {
		roleMenuRepository.deleteById(id);
	}

	public Page<RoleMenu> searchRoleMenu(RoleMenu roleMenu, PageRequest pageable) {
		return roleMenuRepository.searchRoleMenu(roleMenu.getKey(), roleMenu.getRoleKey(), roleMenu.getMenuKey(),
				pageable);

	}

	@Transactional
	public RoleMenu saveRoleMenu(RoleMenu roleMenu) {

		return roleMenuRepository.save(roleMenu);
	}

	@Transactional
	public RoleMenu updateRoleMenu(Long id, RoleMenu roleMenu) {

		Optional<RoleMenu> existingRoleMenus = roleMenuRepository.findById(id);

		if (existingRoleMenus.isPresent()) {
			RoleMenu existingRoleMenu = existingRoleMenus.get();

			existingRoleMenu.setRoleKey(roleMenu.getRoleKey());

			existingRoleMenu.setMenuKey(roleMenu.getMenuKey());

			return roleMenuRepository.save(existingRoleMenu);
		} else {
			throw new EntityNotFoundException("RoleMenu not found for id: " + id);
		}
	}
}
