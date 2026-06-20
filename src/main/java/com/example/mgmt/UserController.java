package com.example.mgmt;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@CrossOrigin(allow="http://l")
public class UserController {
	
	@Autowired
	private UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	@GetMapping("/users")
	public List<User> getUsers(){
		return userService.findAll();
	}
	
	@PostMapping("/users")
	public User addUser(@RequestBody User user) {
		return userService.saveUser(user);
	}
	
}
