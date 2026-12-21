
package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.entity.User;
import com.example.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repo;

    // SAVE
    @Override
    public User saveUser(User user) {
        return repo.save(user);
    }
// FETCH ALL

        @Override
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // UPDATE
    @Override
    public User updateUser(Integer id, User user) {

        User oldUser = repo.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("User not found"));

        oldUser.setName(user.getName());
        oldUser.setEmail(user.getEmail());

        return repo.save(oldUser);
    }

    // DELETE
    @Override
    public void deleteUser(Integer id) {

        User user = repo.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("User not found"));

        repo.delete(user);
    }

    @Override
    public Page<User> sortedAndPaginatedUser(
            Integer pageNumber,
            Integer pageSize,
            Sort sort) {

        Pageable page = PageRequest.of(
            pageNumber, pageSize, sort
        );

        return repo.findAll(page);
    }
}
