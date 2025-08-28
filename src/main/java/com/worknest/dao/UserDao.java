package com.worknest.dao;

import com.worknest.model.User;
import java.util.List;

public interface UserDao {
    void save(User user);
    User findByUsername(String username);
    List<User> findAll();
    User findById(int id);
    void deleteById(int id);
}