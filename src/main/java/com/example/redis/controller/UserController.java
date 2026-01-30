package com.example.redis.controller;

import com.example.redis.model.User;
import com.example.redis.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/user")
    public String add(@RequestBody User user) {
        return service.addUser(user);
    }

    @GetMapping("/user/{userId}")
    public User getUser(@PathVariable Integer userId) {
        return service.getUser(userId);
    }

    @GetMapping("/users")
    public Collection<User> getAllUsers() {
        return service.getAllUsers();
    }
}
