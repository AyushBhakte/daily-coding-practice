
package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.User;
import com.example.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repo;

    // Insert User
    @Override
    public User save(User user) {
        return repo.save(user);
    }

    // Fetch All Users
    @Override
    public List<User> getAllUser() {
        return repo.findAll();
    }

    // Update User
    @Override
    public User updateUser(Integer id, User user) {

        Optional<User> userOpt = repo.findById(id);

        if (userOpt.isEmpty()) {
            throw new RuntimeException(
                "Provided User ID is not present"
            );
        }

        User existingUser = userOpt.get();

        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());
        existingUser.setPassword(user.getPassword());

        return repo.save(existingUser);
    }
}
