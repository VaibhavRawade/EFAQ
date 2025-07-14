package com.eFaq.controller;

import java.util.Collections;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.eFaq.entity.Menu;
import com.eFaq.service.MenuService;
import com.eFaq.utils.CustomResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/menu-master")
public class MenuController {

	@Autowired
	private MenuService menuService;

	@Autowired
	private Environment env;

	private static final Logger log = LoggerFactory.getLogger(MenuController.class);

	@GetMapping("/{id}")
	public ResponseEntity<CustomResponse<Menu>> getMenuById(@PathVariable String id) {
		try {
			log.info("Fetching Menu with ID: {}", id);

			Optional<Menu> menu = menuService.findById(id);

			if (menu.isPresent()) {
				log.info("Menu found: {}", menu.get());
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), env.getProperty("data.found"), menu.get()));
			} else {
				log.warn("No Menu found for ID: {}", id);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
						new CustomResponse<>(HttpStatus.NOT_FOUND.value(), env.getProperty("data.notFound"), null));
			}
		} catch (Exception e) {
			log.error("Error occurred during getMenuById:", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), env.getProperty("server.error.msg"), null));
		}
	}

	@GetMapping // Get all
	public ResponseEntity<CustomResponse<Page<Menu>>> getAllMenus(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		try {
			log.info("Fetching all Menus with page: {} and size: {}", page, size);

			PageRequest pageable = PageRequest.of(page, size);
			Page<Menu> menus = menuService.findAll(pageable);

			if (menus.hasContent()) {
				log.info("Menus found: {}", menus.getTotalElements());
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), env.getProperty("data.found"), menus));
			} else {
				log.warn("No Menus found");
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
						new CustomResponse<>(HttpStatus.NO_CONTENT.value(), env.getProperty("data.notFound"), menus));
			}
		} catch (Exception e) {
			log.error("Error occurred during getAllMenus:", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), env.getProperty("server.error.msg"), null));
		}
	}

	@GetMapping("/search")
	public ResponseEntity<CustomResponse<Page<Menu>>> searchMenu(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size, @RequestBody Menu request) {
		try {
			log.info("Searching Menus with page: {}, size: {} and request: {}", page, size, request);

			PageRequest pageable = PageRequest.of(page, size);
			Page<Menu> menus;

			if (request.getKey() != null) {
				Optional<Menu> menu = menuService.findById(request.getKey());
				menus = menu.isPresent() ? new PageImpl<>(Collections.singletonList(menu.get()), pageable, 1)
						: Page.empty();
			} else if (request.getMenu() != null || request.getMenuMar() != null) {
				menus = menuService.searchMenu(request, pageable);
			} else {
				menus = menuService.findAll(pageable);
			}

			if (menus.hasContent()) {
				log.info("Menus found: {}", menus.getTotalElements());
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), env.getProperty("data.found"), menus));
			} else {
				log.warn("No Menus found for the given criteria");
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
						new CustomResponse<>(HttpStatus.NO_CONTENT.value(), env.getProperty("data.notFound"), menus));
			}
		} catch (Exception e) {
			log.error("Error occurred during searchMenu:", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), env.getProperty("server.error.msg"), null));
		}
	}

	@PostMapping // Save
	public ResponseEntity<CustomResponse<Menu>> saveMenu(@Valid @RequestBody Menu menu) {
		try {
			log.info("Saving Menu: {}", menu);

			Menu savedMenu = menuService.saveMenu(menu);

			if (savedMenu != null) {
				log.info("Menu successfully saved: {}", savedMenu);
				return ResponseEntity.status(HttpStatus.CREATED).body(
						new CustomResponse<>(HttpStatus.CREATED.value(), env.getProperty("save.success"), savedMenu));
			} else {
				log.error("Failed to save Menu.");
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
						HttpStatus.INTERNAL_SERVER_ERROR.value(), env.getProperty("fail.save"), null));
			}
		} catch (Exception e) {
			log.error("Error occurred during saveMenu:", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), env.getProperty("server.error.msg"), null));
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<CustomResponse<Menu>> updateMenu(@PathVariable String id, @Valid @RequestBody Menu menu) {
		try {
			log.info("Updating Menu with ID: {} and Menu: {}", id, menu);

			if (menu.getKey() == null || !id.equals(menu.getKey())) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new CustomResponse<>(
						HttpStatus.BAD_REQUEST.value(), env.getProperty("update.fail.invalidKey"), null));
			}

			Menu updatedMenu = menuService.updateMenu(id, menu);

			if (updatedMenu != null) {
				log.info("Menu successfully updated: {}", updatedMenu);
				return ResponseEntity.ok(
						new CustomResponse<>(HttpStatus.OK.value(), env.getProperty("update.success"), updatedMenu));
			} else {
				log.error("Failed to update Menu.");
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new CustomResponse<>(
						HttpStatus.NOT_FOUND.value(), env.getProperty("update.fail.notFound"), null));
			}
		} catch (Exception e) {
			log.error("Error occurred during updateMenu:", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), env.getProperty("server.error.msg"), null));
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CustomResponse<Void>> deleteMenu(@PathVariable String id) {
		try {
			log.info("Deleting Menu with ID: {}", id);

			Optional<Menu> menu = menuService.findById(id);

			if (menu.isPresent()) {
				menuService.deleteById(id);
				log.info("Menu successfully deleted: {}", id);
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), env.getProperty("delete.success"), null));
			} else {
				log.error("Menu not found for ID: {}", id);
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), env.getProperty("delete.fail"), null));
			}
		} catch (Exception e) {
			log.error("Error occurred during deleteMenu:", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), env.getProperty("server.error.msg"), null));
		}
	}
}
