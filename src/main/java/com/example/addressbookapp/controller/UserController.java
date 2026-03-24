package com.example.addressbookapp.controller;

import com.example.addressbookapp.entity.User;
import com.example.addressbookapp.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRepository repo;

    public UserController(UserRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(repo.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        return repo.findById(id)
                .map(user -> ResponseEntity.ok(user))
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ POST (CREATE)
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User saved = repo.save(user);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
        return repo.findById(id)
                .map(user -> {
                    user.setName(updatedUser.getName());
                    user.setEmail(updatedUser.getEmail());
                    repo.save(user);
                    return ResponseEntity.ok(user);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        return repo.findById(id)
                .map(user -> {
                    repo.delete(user);
                    return ResponseEntity.ok("Deleted Successfully");
                })
                .orElse(ResponseEntity.notFound().build());
    }
}