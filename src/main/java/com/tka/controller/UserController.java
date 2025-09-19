package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tka.entity.User;
import com.tka.model.LoginRequest;
import com.tka.service.UserServiceImpl;

@CrossOrigin("*")
@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserServiceImpl userServiceImpl;

	@PostMapping("/createUser")
	public String createUser(@RequestBody User user) {
		return userServiceImpl.createUser(user);
	}

	@DeleteMapping("/deleteUser/{username}")
	public String deleteUser(@PathVariable String username) {
		return userServiceImpl.deleteUser(username);
	}

	@GetMapping("/allUsers")
	public List<User> getAllUsers() {
		return userServiceImpl.getAllUsers();
	}

	@GetMapping("/getUser/{username}")
	public User getUserById(@PathVariable String username) {
		return userServiceImpl.getUserById(username);
	}

	@PutMapping("/updateUser")
	public String updateUser(@RequestBody User user) {
		return userServiceImpl.updateUser(user);
	}

	@PostMapping("/login")
	public User authenticateUser(@RequestBody LoginRequest loginRequest) {
		return userServiceImpl.authenticateUser(loginRequest);
	}
}
