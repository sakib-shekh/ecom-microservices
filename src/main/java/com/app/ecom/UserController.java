package com.app.ecom;

import com.app.ecom.utility.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {
    final private UserService userService;


    @GetMapping("api/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.fetchAllUsers());
//        return new ResponseEntity<>(userService.fetchAllUsers(),HttpStatus.OK);
    }

    @GetMapping("api/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        return userService.fetchUser(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("api/users")
    public List<User> createUser(@RequestBody User user) {
        return userService.addUser(user);
    }
    @PutMapping("api/users/{id}")
    public String updateUser(@RequestBody User user,@PathVariable Long id)
    {
        return userService.updateUser(user,id);
    }

}
