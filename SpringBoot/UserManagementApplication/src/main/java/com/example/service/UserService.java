
package com.example.service;

import java.util.List;
import com.example.entity.User;

public interface UserService {

    User save(User user);

    List<User> getAllUser();

    User updateUser(Integer id, User user);

}
