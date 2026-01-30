package com.example.HikariConnectionPool.Controller;

import com.example.HikariConnectionPool.Model.User;
import com.example.HikariConnectionPool.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("users")
public class UserController {
    @Autowired
    UserService userService;


    @GetMapping
    public List<User> getUser(){
        return userService.getUser();
    }


    @PostMapping
    public String createUser(@RequestBody User user){
        userService.createUser(user);
        return  "user created";
    }
    @GetMapping("/{userId}")
    public User getUserById(@PathVariable Long userId){

        return userService.getUserBYId(userId);
    }

    @PutMapping("/{userId}")
    public User updateUser(@PathVariable Long userId,@RequestBody User user){
        return userService.updateUser(userId,user);
    }
    @DeleteMapping("/{userId}")
    public String deleteUser(@PathVariable Long userId){
         userService.deleteUser(userId);
        return "user deleted";
    }



}
