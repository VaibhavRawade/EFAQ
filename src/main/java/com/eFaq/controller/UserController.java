package com.eFaq.controller;

import java.util.Date;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.eFaq.config.JwtUtil;
import com.eFaq.entity.User;
import com.eFaq.entity.UserModel;
import com.eFaq.service.UserService;
import com.eFaq.utils.CustomResponse;
import com.eFaq.utils.LoginResponse;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*")
public class UserController {

	@Autowired
	private UserService userService;

	private static final Logger log = LoggerFactory.getLogger(UserController.class);

	@Value("${jwt.secret}")
	private String jwtSecret;
	
	@Autowired
    private  JwtUtil jwtUtil;


	@PostMapping("/login")
	public ResponseEntity<CustomResponse<LoginResponse>> login(@RequestBody UserModel user, HttpServletResponse response) {
	    try {
	        LoginResponse loginResponse = userService.login(user);
	        if ("LoggedIn".equals(loginResponse.getMessage())) {
	            String token =jwtUtil.generateToken(user);
	            loginResponse.setToken(token);

	            // Create a cookie for the session token
	            Cookie cookie = new Cookie("SESSIONID", token);
	            cookie.setPath("/");                // Cookie valid for the entire application
	            cookie.setHttpOnly(true);           // Protect against XSS
	            cookie.setSecure(true);             // Ensure cookie is sent over HTTPS
	            cookie.setMaxAge(60 * 60);          // Set cookie expiration (1 hour)
	        //    cookie.setSameSite("None");         // Allow cross-site cookie

	            // Add the cookie to the response
	            response.addCookie(cookie);
 
	            return ResponseEntity
	                    .ok(new CustomResponse<>(HttpStatus.OK.value(), "Login successful", loginResponse));
	        } else {
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	                    .body(new CustomResponse<>(HttpStatus.UNAUTHORIZED.value(), "Can't Login", null));
	        }
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Error Occurred", null));
	    }
	}

	@PostMapping("/logout")
	public ResponseEntity<CustomResponse<String>> logoutUser(@RequestHeader(HttpHeaders.AUTHORIZATION) String token,

			@RequestBody User user) {
		log.info("Inside the logoutUser");
		try {
			if (token != null && token.startsWith("Bearer ")) {
				token = token.substring(7);
			}
			String message = userService.logoutUser(user.getEmail(), token);

			if ("Logout successful".equals(message)) {
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(), "Logout successful", null));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Can't Change Password", null));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "Error Occurred", null));
		}
	}

	// Get user by ID
	@GetMapping("/{id}")
	public ResponseEntity<CustomResponse<User>> getUserById(@PathVariable Integer id) {
		try {
			log.info("Fetching user by ID: {}", id);
			Optional<User> user = userService.getUserById(id);
			if (user.isPresent()) {
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), "User retrieved successfully", user.get()));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "User not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while fetching user by ID", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving user", null));
		}
	}

	// Get all users with pagination
	@GetMapping
	public ResponseEntity<CustomResponse<Page<User>>> getAllUsers(
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "10") int size) {
		try {
			log.info("Fetching all users with page: {} and size: {}", page, size);
			Pageable pageable = PageRequest.of(page, size);
			Page<User> userPage = userService.getAllUsers(pageable);
			return ResponseEntity
					.ok(new CustomResponse<>(HttpStatus.OK.value(), "Users retrieved successfully", userPage));
		} catch (Exception e) {
			log.error("Error occurred while getting all users", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error retrieving users", null));
		}
	}

	// Search users with optional filters
	@GetMapping("/search")
	public ResponseEntity<CustomResponse<Page<User>>> searchUsers(
			@RequestParam(value = "firstName", required = false) String firstName,
			@RequestParam(value = "lastName", required = false) String lastName,
			@RequestParam(value = "email", required = false) String email,
			@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "10") int size) {
		try {
			log.info("Searching users with firstName: {}, lastName: {}, email: {} with page: {} and size: {}",
					firstName, lastName, email, page, size);
			Pageable pageable = PageRequest.of(page, size);
			Page<User> userPage = userService.searchUsers(firstName, lastName, email, pageable);
			if (userPage.hasContent()) {
				return ResponseEntity.ok(new CustomResponse<>(HttpStatus.OK.value(), "Users found", userPage));
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT)
						.body(new CustomResponse<>(HttpStatus.NO_CONTENT.value(), "No users found", userPage));
			}
		} catch (Exception e) {
			log.error("Error occurred while searching users", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
					new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error searching users", null));
		}
	}

	// Create a new user
	@PostMapping
	public ResponseEntity<CustomResponse<User>> createUser(@Valid @RequestBody User user) {
		try {
			log.info("Attempting to create new user");
			User createdUser = userService.createUser(user);
			return ResponseEntity.status(HttpStatus.CREATED)
					.body(new CustomResponse<>(HttpStatus.CREATED.value(), "User created successfully", createdUser));
		} catch (Exception e) {
			log.error("Error occurred while creating user", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error creating user", null));
		}
	}

	// Update existing user
	@PutMapping("/{id}")
	public ResponseEntity<CustomResponse<User>> updateUser(@PathVariable Integer id, @Valid @RequestBody User user) {
		try {
			log.info("Attempting to update user with ID: {}", id);
			Optional<User> updatedUser = userService.updateUser(id, user);
			if (updatedUser.isPresent()) {
				return ResponseEntity.ok(
						new CustomResponse<>(HttpStatus.OK.value(), "User updated successfully", updatedUser.get()));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "User not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while updating user", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error updating user", null));
		}
	}

	// Delete user by ID
	@DeleteMapping("/{id}")
	public ResponseEntity<CustomResponse<Void>> deleteUser(@PathVariable Integer id) {
		try {
			log.info("Attempting to delete user with ID: {}", id);
			boolean isRemoved = userService.deleteUser(id);
			if (isRemoved) {
				return ResponseEntity
						.ok(new CustomResponse<>(HttpStatus.OK.value(), "User deleted successfully", null));
			} else {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new CustomResponse<>(HttpStatus.NOT_FOUND.value(), "User not found", null));
			}
		} catch (Exception e) {
			log.error("Error occurred while deleting user", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Error deleting user", null));
		}
	}

	public String generateToken(UserModel user) {
		long expirationTimeInMillis = 10 * 60 * 1000; // 10 minutes in milliseconds
		return Jwts.builder().setSubject(user.getEmail()).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + expirationTimeInMillis))
				.signWith(SignatureAlgorithm.HS256, jwtSecret.getBytes()).compact();
	}
}
