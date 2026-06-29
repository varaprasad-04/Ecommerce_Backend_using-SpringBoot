package com.Ecommerce.demo.Service;

import com.Ecommerce.demo.Model.User;
import com.Ecommerce.demo.Repositry.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServices {

    @Autowired
    private UserRepo repo;

    public User Register(User user) {

        if(repo.findByEmail(user.getEmail()).isPresent()){
            throw new RuntimeException("User already Exists");
        }
        return repo.save(user);
    }

    public String login(String email, String password) {
        User user=repo.findByEmail(email).orElse(null);
        if(user !=null && user.getPassword().equals(password))
            return "login success";

        return "Invalid email or password";
    }
    public List<User> getAllUsers(){
        return repo.findAll();
    }

    public User getById(Integer id) {
        return repo.getById(Long.valueOf(id));
    }

    public User update(User user) {
        return repo.save(user);
    }

    public String delete(Long id) {
        repo.deleteById(id);
        return "user deleted successfull";
    }
}
