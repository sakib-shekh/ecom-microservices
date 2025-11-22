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
@RequestMapping("api/users")
public class UserController {
    final private UserService userService;


    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.fetchAllUsers());
//        return new ResponseEntity<>(userService.fetchAllUsers(),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {
        return userService.fetchUser(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UserResponse>  createUser(@RequestBody UserRequest user) {
        return userService.addUser(user).map(ResponseEntity::ok).orElseGet(()-> ResponseEntity.badRequest().build());
    }
    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(@RequestBody UserRequest user,@PathVariable Long id)
    {
        boolean isUpdated= userService.updateUser(user,id);
        if(isUpdated)
            return ResponseEntity.ok("User updated successfully!");
        return ResponseEntity.notFound().build();


    }

}
