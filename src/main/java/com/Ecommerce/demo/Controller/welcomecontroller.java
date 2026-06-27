package com.Ecommerce.demo.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class welcomecontroller {
    @RequestMapping("/")
    public String greet(){
        return "Welcome Vara Prasad......";
    }
    @RequestMapping("/about")
    public String about(){
        return "This is from the tomcat server";
    }
}
