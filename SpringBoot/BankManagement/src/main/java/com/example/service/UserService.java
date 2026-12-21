
package com.example.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

import com.example.entity.User;

public interface UserService {

    // SAVE
    User saveUser(User user);

    //Fetch All
	List<User> getAllUsers();

	//Update
	User updateUser(Integer id, User user);

	//delete
	void deleteUser(Integer id);

	Page<User> sortedAndPaginatedUser(Integer pageNumber, Integer pageSize, Sort sort);
}
