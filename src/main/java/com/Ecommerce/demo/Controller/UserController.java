package com.Ecommerce.demo.Controller;

import com.Ecommerce.demo.Model.User;
import com.Ecommerce.demo.Service.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/users")
public class UserController {
    //@GetMapping("/users")
    @Autowired
    private UserServices service;

    @PutMapping("/register")
    public User register(@RequestBody User user){
        return service.Register(user);
    }
    @PostMapping("/login")
    public String login(@RequestBody User user){
        return service.login(user.getEmail(),user.getPassword());
    }
    @GetMapping
    public List<User> getAllUser(){
        return service.getAllUsers();
    }
    @GetMapping("{id}")
    public  User getById(@PathVariable Integer id){
        return service.getById(id);
    }
    @PutMapping
    public User update(@RequestBody User user){
        return service.update(user);
    }
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id){
        return service.delete(id);
    }

}
