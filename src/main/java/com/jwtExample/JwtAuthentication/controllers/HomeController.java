package com.jwtExample.JwtAuthentication.controllers;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jwtExample.JwtAuthentication.models.User;
import com.jwtExample.JwtAuthentication.services.UserService;

@RestController
@RequestMapping("/home")
public class HomeController {

    @Autowired
    private UserService userService;

    // http://localhost:8080/home/users
    // @GetMapping("/users")
    // public String getUser(){
    //     System.out.println("Getting users");
    //     return "Users";
    // }


    // http://localhost:8080/home/users
    @GetMapping("/users")
    public List<User> getUser(){
        System.out.println("Getting users");
        return this.userService.getUsers();
    }

    @GetMapping("/current-user")
    public String getLoggedInUser(Principal principal){
        return principal.getName();
    }
}
