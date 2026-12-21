package com.example.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.User;

@RestController
public class FirstController {
	
	List<User> users = new ArrayList<>();
	
	@GetMapping("/home")
	public String greet() {
		return "Welcome to Spring Boot";
	}
	
	@PostMapping("/insert")
	public User insertUser(@RequestBody User user) 
	{
		users.add(user);
		return user;
	}
	
	@GetMapping("/get-all-users")
	public List<User> getAllUsers(){
		return users;
	}
	
	@GetMapping("/get-user-by-id/{id}")
	public User getUserById(@PathVariable Integer id) 
	{
		for(User user : users) {
	
			if(user.getId().equals(id)) {
			return user;
		}
		}
		throw new RuntimeException("User Not Found");
	}
	
	@PutMapping("/update-user/{id}")
	public User updateUser(@PathVariable Integer id, @RequestBody User user) {
		
		
		for(User user2 : users) {
			if(user2.getId().equals(id))
			{
				user2.setName(user.getName());
				user2.setEmail(user.getEmail());
				user2.setPassword(user.getPassword());
				return user2;
			}
		}
		
		throw new RuntimeException("User Not Updated");
	}
	
	@DeleteMapping("/delete-user/{id}")
	public void deleteUser(@PathVariable Integer id) {
	
		ListIterator<User> it = users.listIterator();
		while(it.hasNext()) {
			User user = it.next();
			if(user.getId().equals(id)) {
				it.remove();
			}
		}
	
	}
}
