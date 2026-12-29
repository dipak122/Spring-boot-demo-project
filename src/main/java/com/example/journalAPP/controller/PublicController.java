package com.example.journalAPP.controller;

import com.example.journalAPP.Entity.User;
import com.example.journalAPP.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/public")
public class PublicController {
    public PublicController() {
        System.out.println("I am in health check");
    }

    @Autowired
    private UserService userService;

    @GetMapping("/health-check")
    public String healthCheck() {
        return "OK".toLowerCase();
    }

    @GetMapping
    public List<User> getAllUser() {
        return userService.getAll();
    }


    @PostMapping("/create-user")
    public void createUser(@RequestBody User user) {
        userService.saveEntry(user);
    }


}