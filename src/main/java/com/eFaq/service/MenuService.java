package com.eFaq.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.eFaq.entity.Menu;
import com.eFaq.repository.MenuRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
	public class MenuService {

	@Autowired
	private MenuRepository menuRepository;

	public Page<Menu> findAll(PageRequest pageable) {
		return menuRepository.findAll(pageable);
	}

	public Optional<Menu> findById(String id) {
		return menuRepository.findById(id);
	}
	
	@Transactional
	public Menu saveMenu(Menu menu) {

			return menuRepository.save(menu);
		} 

	@Transactional
	public Menu updateMenu(String id,Menu menu) {

			Optional<Menu> existingMenuOpt = menuRepository.findById(id);
			if (existingMenuOpt.isPresent()) {
				Menu existingMenu = existingMenuOpt.get();
				existingMenu.setMenu(menu.getMenu());
				existingMenu.setMenuMar(menu.getMenuMar());
				return menuRepository.save(existingMenu);
			} else {
				throw new EntityNotFoundException("Menu not found for id: " + id);
			}
		}

	public void deleteById(String id) {
		menuRepository.deleteById(id);
	}

	public Page<Menu> searchMenu(Menu menu,PageRequest pageable) {
		return menuRepository.searchMenu(menu.getKey(), menu.getMenu(), menu.getMenuMar(), pageable);
	}
}


