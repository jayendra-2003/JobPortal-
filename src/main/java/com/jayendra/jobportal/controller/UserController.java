package com.jayendra.jobportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.web.bind.annotation.RestController;

import com.jayendra.jobportal.model.User;
import com.jayendra.jobportal.service.UserService;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/api/users")
    public User addUser(@RequestBody User user) {
        return userService.addUser(user);
    } 
    @GetMapping("/api/users")
     public List<User> getAllTheUsers(){
        List<User> users= userService.getAllTheUsers();
        return users;
    }
    @GetMapping("/api/users/{id}")
    public User getUserById(@PathVariable Long id){
          return userService.getUserById(id);
    } 

    @PutMapping("/api/users/{id}")
    public User updateUserById(@PathVariable Long id,@RequestBody User user){
        return userService.updateUserById(id,user);
    }
    @DeleteMapping("/api/users/{id}")
    public void deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
    }

}