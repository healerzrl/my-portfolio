package com.portfolio.server.controller;

import com.portfolio.server.common.Result;
import com.portfolio.server.entity.User;
import com.portfolio.server.service.UserService;
import com.portfolio.server.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtils jwtUtils;

    @GetMapping
    public Result<List<User>> findAll() {
        return Result.success(userService.findAll());
    }

    @PostMapping
    public Result<String> addUser(@RequestBody User user) {
        userService.addUser(user);
        return Result.success("User created successfully");
    }

    @PutMapping
    public Result<String> updateUser(@RequestBody User user) {
        userService.updateUser(user);
        return Result.success("User updated successfully");
    }

    @DeleteMapping("/{id}")
    public Result<String> deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return Result.success("User deleted successfully");
    }

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody User user){
        User loggedInUser = userService.login(user.getUsername(), user.getPassword());
        if (loggedInUser != null) {
            String token = jwtUtils.generateToken(loggedInUser.getUsername());
            Map<String, Object> data = new HashMap<>();
            data.put("user", loggedInUser);
            data.put("token", token);
            return Result.success(data);
        }
        return Result.error("Invalid username or password");
    }
}
