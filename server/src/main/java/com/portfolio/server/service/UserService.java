package com.portfolio.server.service;

import com.portfolio.server.entity.User;
import java.util.List;

public interface UserService {
    List<User> findAll();
    void addUser(User user);
    void updateUser(User user);
    void deleteUser(Integer id);
    User login(String username, String password);
}
