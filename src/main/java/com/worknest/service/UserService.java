package com.worknest.service;

import com.worknest.model.User;
import java.util.List;

public interface UserService {
    boolean registerUser(User user);
    User loginUser(String username, String password);
    List<User> getAllUsers();
    User getUserById(int id);
}