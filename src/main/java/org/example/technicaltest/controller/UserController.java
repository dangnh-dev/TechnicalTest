package org.example.technicaltest.controller;

import lombok.RequiredArgsConstructor;
import org.example.technicaltest.entity.User;
import org.example.technicaltest.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public String addUser(@RequestBody User user) {
        return userService.addUser(user);
    }
}
