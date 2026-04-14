package com.themaj.shopsphereuserservice.controller;

import com.themaj.shopsphereuserservice.model.User;
import com.themaj.shopsphereuserservice.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return  userService.getUsers();
    }

    @GetMapping("/{id}")

    public Optional<User> getUserById (@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PostMapping
    public User create(@RequestBody User user) {

        return userService.createUser(user);
    }
}
