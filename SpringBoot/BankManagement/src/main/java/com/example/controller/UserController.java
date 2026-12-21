
package com.example.controller;

import java.security.Provider.Service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.User;
import com.example.repository.UserRepository;
import com.example.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class UserController {

    @Autowired
    private UserService service;

    @Autowired
    private UserRepository repo;
    
    // SAVE
    @PostMapping("/save")
    public User saveUser(@RequestBody User user) {
        return service.saveUser(user);
    }

    // FETCH ALL
    @GetMapping("/all-users")
    public List<User> fetchUsers() {
        return service.getAllUsers();
    }

    // UPDATE
    @PutMapping("/update-user/{id}")
    public User updateUser(@PathVariable Integer id,
                           @RequestBody User user) {
        return service.updateUser(id, user);
    }

    // DELETE
    @DeleteMapping("/delete-user/{id}")
    public void deleteUser(@PathVariable Integer id) {
        service.deleteUser(id);
    }
    
    
    @PostMapping()
    public List<User> sortingByName(@RequestParam String sortBy,
    		@RequestParam String order){
    	
    	Sort sort;
    	if(order.equalsIgnoreCase("asc")){
    		sort = Sort.by(sortBy).ascending();
    	}
    	else {
    		sort = Sort.by(sortBy).descending();
    	}
    	return repo.findAll(sort);
    }
    
    @GetMapping("/paginated-users")
    public Page <User> paginatedUsers(@RequestParam Integer pageNumber,
    		@RequestParam Integer pageSize) {
    	Pageable page = PageRequest.of(pageNumber, pageSize);
    	return repo.findAll(page);
    }
    
    @GetMapping("/paginated-sort-users")
    public Page<User> paginatedAndSortedUser(

            @RequestParam Integer pageNumber,
            @RequestParam Integer pageSize,
            @RequestParam String sortBy,
            @RequestParam(defaultValue = "asc") String orderBy) {

        Sort sort = orderBy.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        return service.sortedAndPaginatedUser(
            pageNumber, pageSize, sort
        );
    }    
}
