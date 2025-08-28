package com.worknest.service;

import com.worknest.dao.UserDao;
import com.worknest.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao userDao;

    @Override
    @Transactional
    public boolean registerUser(User user) {
        // Business logic: check if username is already taken
        if (userDao.findByUsername(user.getUsername()) != null) {
            return false; // Username exists
        }
        // NOTE: In a real app, you would hash the password here!
        // For simplicity, we are storing it in plain text.
        userDao.save(user);
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public User loginUser(String username, String password) {
        User user = userDao.findByUsername(username);
        // NOTE: In a real app, you would compare a hashed password!
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public User getUserById(int id) {
        return userDao.findById(id);
    }
}