package com.tka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tka.dao.UserDaoImpl; // Ensure the package path is correct
import com.tka.dao.UserRepository;
import com.tka.entity.User; // Assuming you have a User entity
import com.tka.model.LoginRequest;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl {

	 @Autowired
	    private UserRepository userRepository;

	    // Authenticate user using username and password
	    public User authenticateUser(LoginRequest loginRequest) {
	        User user = userRepository.findByUsername(loginRequest.getUsername());
	        if (user != null && user.getPassword().equals(loginRequest.getPassword())) {
	            return user;
	        }
	        return null; // invalid credentials
	    }

	    // Create new user
	    public String createUser(User user) {
	        userRepository.save(user);
	        return "User created successfully";
	    }

	    // Get all users
	    public List<User> getAllUsers() {
	        return userRepository.findAll();
	    }

	    // Update existing user
	    public String updateUser(User user) {
	        if (userRepository.existsById(user.getUsername())) {
	            userRepository.save(user); // save will update if primary key exists
	            return "User updated successfully";
	        } else {
	            return "User not found";
	        }
	    }

	    // Delete user by ID
	    public String deleteUser(String username) {
	        if (userRepository.existsById(username)) {
	            userRepository.deleteById(username);
	            return "User deleted successfully";
	        } else {
	            return "User not found";
	        }
	    }

	    // Get user by ID
	    public User getUserById(String username) {
	        Optional<User> user = userRepository.findById(username);
	        return user.orElse(null);
	    }
}
