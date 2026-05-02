package com.app.ecom;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UserController {

    public List<UserResponse> userList = new ArrayList<>();

    @GetMapping("/get/users")
    public List<UserResponse> getAllUsers(){
        return userList;
    }

    @PostMapping("/save/users")
    public List<UserResponse> saveUsers(@RequestBody UserResponse userResponse) {
         userList.add(userResponse);
         return userList;
    }
}
