package com.eFaq.service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.eFaq.entity.User;
import com.eFaq.entity.UserModel;
import com.eFaq.repository.UserRepository;
import com.eFaq.utils.LoginResponse;
import com.eFaq.utils.Utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;
	

	@Value("${jwt.secret}")
	private String jwtSecret;

	private Set<String> invalidatedTokens = new HashSet<>();

	@SuppressWarnings("unused")
	public LoginResponse login(UserModel user) {
		User existingUser = userRepository.findByEmail(user.getEmail());
		
		existingUser.setPassword(Utils.encryptPassword(existingUser.getPassword()));

		if (existingUser != null ) {
			existingUser.setLastLoginDate(LocalDateTime.now());
			userRepository.save(existingUser);

//			List<Menu> menuList = getMenuListForUser(existingUser);
			return new LoginResponse("LoggedIn", existingUser);
		} else {
			return new LoginResponse("Invalid username or password",  null);
		}
	}
	public String logoutUser(String username, String token) {
		boolean isTokenValid = validateToken(username, token);

		if (isTokenValid) {
			invalidateToken(token);
			return "Logout successful";
		} else {
			return "Invalid token or user not found";
		}
	}


	  private boolean validateToken(String username, String token) {
	        if (invalidatedTokens.contains(token)) {
	            return false;
	        }

	        try {
	            Claims claims = Jwts.parserBuilder() // Use parserBuilder() for newer versions
	                    .setSigningKey(jwtSecret) // Ensure this matches the key used for signing
	                    .build()
	                    .parseClaimsJws(token)
	                    .getBody();

	            // Check if the token belongs to the given username
	            return claims.getSubject().equals(username);
	        } catch (Exception e) {
	            // Log the exception for debugging
	            System.err.println("Token validation failed: " + e.getMessage());
	            return false; // Token is invalid (e.g., signature is invalid, expired, etc.)
	        }
	    }
	    private void invalidateToken(String token) {
	        invalidatedTokens.add(token);
	    }

	    public boolean isTokenInvalidated(String token) {
	        return invalidatedTokens.contains(token);
	    }

	

	// Get all users with pagination
	public Page<User> getAllUsers(Pageable pageable) {
		//pageable = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), Sort.by(Sort.Order.desc("userid")));
		return userRepository.findAll(pageable);
	}

	// Get user by ID
	public Optional<User> getUserById(Integer id) {
		return userRepository.findById(id);
	}

	// Search users by optional filters with pagination
	public Page<User> searchUsers(String firstName, String lastName, String email, Pageable pageable) {
		if (firstName != null && lastName != null && email != null) {
			return userRepository.findByFirstNameAndLastNameAndEmail(firstName, lastName, email, pageable);
		} else if (firstName != null && lastName != null) {
			return userRepository.findByFirstNameAndLastName(firstName, lastName, pageable);
		} else if (firstName != null && email != null) {
			return userRepository.findByFirstNameAndEmail(firstName, email, pageable);
		} else if (lastName != null && email != null) {
			return userRepository.findByLastNameAndEmail(lastName, email, pageable);
		} else if (firstName != null) {
			return userRepository.findByFirstName(firstName, pageable);
		} else if (lastName != null) {
			return userRepository.findByLastName(lastName, pageable);
		} else if (email != null) {
			return userRepository.findByEmail(email, pageable);
		} else {
			return userRepository.findAll(pageable); // Default behavior
		}
	}

	// Create a new user
	public User createUser(User user) {
	    user.setPassword(Utils.encryptPassword(user.getPassword()));

		return userRepository.save(user);
	}

	// Update existing user
	public Optional<User> updateUser(Integer id, User user) {
		if (userRepository.existsById(id)) {
			user.setUserId(id); // Make sure the ID is set correctly
			return Optional.of(userRepository.save(user));
		} else {
			return Optional.empty();
		}
	}

	// Delete user by ID
	public boolean deleteUser(Integer id) {
		if (userRepository.existsById(id)) {
			userRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}
}
