package com.testangola.testangola.controller;

import com.testangola.testangola.dto.RegisterRequest;
import com.testangola.testangola.dto.UserResponse;
import com.testangola.testangola.models.User;
import com.testangola.testangola.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponse> findAll() {
        return userService.findAll().stream().map(UserResponse::from).toList();
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody RegisterRequest request) {
        try {
            return ResponseEntity.ok(UserResponse.from(userService.register(request)));
        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().body(exception.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(@PathVariable Long id, @RequestBody UserResponse request) {
        return userService.findById(id).map(user -> {
            user.setFullName(request.fullName());
            user.setEmail(request.email());
            user.setRole(request.role());
            return ResponseEntity.ok(UserResponse.from(userService.save(user)));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!userService.existsById(id)) return ResponseEntity.notFound().build();
        userService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
