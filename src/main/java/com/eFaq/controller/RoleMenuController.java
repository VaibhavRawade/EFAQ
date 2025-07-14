package com.eFaq.controller;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.eFaq.entity.RoleMenu;
import com.eFaq.service.RoleMenuService;
import com.eFaq.utils.CustomResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/rolemenu-master")
@CrossOrigin(origins = "*")
public class RoleMenuController {

	@Autowired
	private RoleMenuService roleMenuService;

	@Autowired
	private Environment env;

	private static final Logger log = LoggerFactory.getLogger(RoleMenuController.class);

	@GetMapping("/{id}")
	public ResponseEntity<CustomResponse<RoleMenu>> getRoleMenuById(@PathVariable Long id) {
		try {
			log.info("Fetching RoleMenu with ID: {}", id);

			Optional<RoleMenu> roleMenu = roleMenuService.findById(id);

			if (roleMenu.isPresent()) {
				log.info("RoleMenu found: {}", roleMenu.get());
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), env.getProperty("data.found"), roleMenu.get()));
			} else {
				log.warn("No RoleMenu found for ID: {}", id);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
						new CustomResponse<>(HttpStatus.NOT_FOUND.value(), env.getProperty("data.notFound"), null));
			}
		} catch (Exception e) {
			log.error("Error occurred during getRoleMenuById:", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), env.getProperty("server.error.msg"), null));
		}
	}

	@GetMapping // Get all RoleMenus
	public ResponseEntity<CustomResponse<Page<RoleMenu>>> getAllRoleMenus(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		try {
			log.info("Fetching all RoleMenus with page: {} and size: {}", page, size);

			PageRequest pageable = PageRequest.of(page, size);
			Page<RoleMenu> roleMenus = roleMenuService.getAllRoleMenu(pageable);

			if (roleMenus.hasContent()) {
				log.info("RoleMenus found: {}", roleMenus.getTotalElements());
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), env.getProperty("data.found"), roleMenus));
			} else {
				log.warn("No RoleMenus found");
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new CustomResponse<>(
						HttpStatus.NO_CONTENT.value(), env.getProperty("data.notFound"), roleMenus));
			}
		} catch (Exception e) {
			log.error("Error occurred during getAllRoleMenus:", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), env.getProperty("server.error.msg"), null));
		}
	}

	@GetMapping("/search")
	public ResponseEntity<CustomResponse<Page<RoleMenu>>> searchRoleMenu(@RequestBody RoleMenu request,
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
		try {
			log.info("Searching RoleMenus with request: {}, page: {}, size: {}", request, page, size);

			PageRequest pageable = PageRequest.of(page, size);
			Page<RoleMenu> roleMenus;

			if (request.getRoleKey()  != null || request.getMenuKey() != null) {
				roleMenus = roleMenuService.searchRoleMenu(request, pageable);
			} else {
				roleMenus = Page.empty();
			}

			if (roleMenus.hasContent()) {
				log.info("RoleMenus found: {}", roleMenus.getTotalElements());
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), env.getProperty("data.found"), roleMenus));
			} else {
				log.warn("No RoleMenus found for the given criteria");
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new CustomResponse<>(
						HttpStatus.NO_CONTENT.value(), env.getProperty("data.notFound"), roleMenus));
			}
		} catch (Exception e) {
			log.error("Error occurred during searchRoleMenu:", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), env.getProperty("server.error.msg"), null));
		}
	}

	@PostMapping // Save RoleMenu
	public ResponseEntity<CustomResponse<RoleMenu>> saveRoleMenu(@Valid @RequestBody RoleMenu roleMenu) {
		try {
			log.info("Saving RoleMenu: {}", roleMenu);

			RoleMenu savedRoleMenu = roleMenuService.saveRoleMenu(roleMenu);

			if (savedRoleMenu != null) {
				log.info("RoleMenu successfully saved: {}", savedRoleMenu);
				return ResponseEntity.status(HttpStatus.CREATED).body(new CustomResponse<>(HttpStatus.CREATED.value(),
						env.getProperty("save.success"), savedRoleMenu));
			} else {
				log.error("Failed to save RoleMenu.");
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
						HttpStatus.INTERNAL_SERVER_ERROR.value(), env.getProperty("fail.save"), null));
			}
		} catch (Exception e) {
			log.error("Error occurred during saveRoleMenu:", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), env.getProperty("server.error.msg"), null));
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<CustomResponse<RoleMenu>> updateRoleMenu(@PathVariable Long id,
			@Valid @RequestBody RoleMenu roleMenu) {
		try {
			log.info("Updating RoleMenu with ID: {} and RoleMenu: {}", id, roleMenu);

			if (roleMenu.getKey() == null || !id.equals(roleMenu.getKey())) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new CustomResponse<>(
						HttpStatus.BAD_REQUEST.value(), env.getProperty("update.fail.invalidKey"), null));
			}

			RoleMenu updatedRoleMenu = roleMenuService.updateRoleMenu(id, roleMenu);

			if (updatedRoleMenu != null) {
				log.info("RoleMenu successfully updated: {}", updatedRoleMenu);
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(), env.getProperty("update.success"),
						updatedRoleMenu));
			} else {
				log.error("Failed to update RoleMenu.");
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new CustomResponse<>(
						HttpStatus.NOT_FOUND.value(), env.getProperty("update.fail.notFound"), null));
			}
		} catch (Exception e) {
			log.error("Error occurred during updateRoleMenu:", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), env.getProperty("server.error.msg"), null));
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<CustomResponse<Void>> deleteRoleMenu(@PathVariable Long id) {
		try {
			log.info("Deleting RoleMenu with ID: {}", id);

			Optional<RoleMenu> roleMenu = roleMenuService.findById(id);

			if (roleMenu.isPresent()) {
				roleMenuService.deleteById(id);
				log.info("RoleMenu successfully deleted: {}", id);
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), env.getProperty("delete.success"), null));
			} else {
				log.error("RoleMenu not found for ID: {}", id);
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), env.getProperty("delete.fail"), null));
			}
		} catch (Exception e) {
			log.error("Error occurred during deleteRoleMenu:", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CustomResponse<>(
					HttpStatus.INTERNAL_SERVER_ERROR.value(), env.getProperty("server.error.msg"), null));
		}
	}
}
