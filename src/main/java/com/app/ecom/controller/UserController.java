package com.app.ecom.controller;

import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.service.UserService;
import com.app.ecom.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {
    final private UserService userService;


    @GetMapping("api/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.fetchAllUsers());
//        return new ResponseEntity<>(userService.fetchAllUsers(),HttpStatus.OK);
    }

    @GetMapping("api/users/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {
        return userService.fetchUser(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("api/users")
    public ResponseEntity<String>  createUser(@RequestBody UserRequest user) {
        userService.addUser(user);
        return ResponseEntity.ok("user created successfully");
    }
    @PutMapping("api/users/{id}")
    public ResponseEntity<String> updateUser(@RequestBody UserRequest user,@PathVariable Long id)
    {
        boolean isUpdated= userService.updateUser(user,id);
        if(isUpdated)
            return ResponseEntity.ok("User updated successfully!");
        return ResponseEntity.notFound().build();


    }

}
