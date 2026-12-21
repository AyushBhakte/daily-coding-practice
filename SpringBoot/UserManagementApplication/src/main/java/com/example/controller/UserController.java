
package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.entity.User;
import com.example.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService service;

    // Insert User
    @PostMapping("/insert-user")
    public User saveUser(@RequestBody User user) {
        return service.save(user);
    }

    // Fetch All Users
    @GetMapping("/fetch-all-users")
    public List<User> getAllUsers() {
        return service.getAllUser();
    }

    // Update User
    @PutMapping("/update-user/{id}")
    public User updateUser(
            @PathVariable Integer id,
            @RequestBody User user) {

        return service.updateUser(id, user);
    }
}
