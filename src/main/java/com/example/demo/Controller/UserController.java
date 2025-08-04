package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.User;
import com.example.demo.Service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	@Autowired
	private UserService userService;
@PostMapping("/register")
public String UserRegistration(@RequestBody User user) {
	return userService.UserRegistration(user);
}
@PostMapping("/login")
public String UserLogin(@RequestParam String userName, @RequestParam String password) {
	return userService.UserLogin(userName,password);
}
@GetMapping("/{id}")
public User getUserById(@PathVariable Long id) {
	return userService.getUserById(id);
}
@PostMapping("/All")
public List<User> getAllUsers(){
	return userService.getAllUsers();
}
}
