package com.jwtExample.JwtAuthentication.services;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.jwtExample.JwtAuthentication.models.User;

@Service
public class UserService {
    private List<User> store = new ArrayList<>();

    public UserService() {
        store.add(new User(UUID.randomUUID().toString(), "Om Pimple", "om@gmail.com"));
        store.add(new User(UUID.randomUUID().toString(), "Rohit Pimple", "rohit@gmail.com"));
        store.add(new User(UUID.randomUUID().toString(), "Shlok Karde", "shlok@gmail.com"));
        store.add(new User(UUID.randomUUID().toString(), "Purva Wadke", "purva@gmail.com"));
    }

    public List<User> getUsers() {
        return store;
    }   
}
