package com.vam.genai.genrespwrapper.controller;

import com.vam.genai.genrespwrapper.dto.ApiResponse;
import com.vam.genai.genrespwrapper.entity.User;
import com.vam.genai.genrespwrapper.service.UserService;
import com.vam.genai.genrespwrapper.util.ResponseWrapper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<User>>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<User> userPage = userService.getAllUsers(pageable);
        return ResponseWrapper.<List<User>>success()
                .data(userPage.getContent())
                .message("Users retrieved successfully")
                .toResponseEntity();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<User>> getUserById(@PathVariable Long id) {
        Optional<User> user = userService.getUserById(id);
        return user.map(u -> ResponseWrapper.<User>success()
                        .data(u)
                        .message("User retrieved successfully")
                        .toResponseEntity())
                .orElse(ResponseWrapper.<User>notFound()
                        .message("User with id " + id + " not found")
                        .toResponseEntity());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<User>> createUser(@Valid @RequestBody User user) {
        try {
            User createdUser = userService.createUser(user);
            return ResponseWrapper.<User>created()
                    .data(createdUser)
                    .message("User created successfully")
                    .toResponseEntity();
        } catch (Exception e) {
            return ResponseWrapper.<User>badRequest()
                    .message("Failed to create user: " + e.getMessage())
                    .toResponseEntity();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<User>> updateUser(@PathVariable Long id, @Valid @RequestBody User userDetails) {
        try {
            User updatedUser = userService.updateUser(id, userDetails);
            return ResponseWrapper.<User>updated()
                    .data(updatedUser)
                    .message("User updated successfully")
                    .toResponseEntity();
        } catch (RuntimeException e) {
            return ResponseWrapper.<User>notFound()
                    .message("Failed to update user: " + e.getMessage())
                    .toResponseEntity();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return ResponseWrapper.<String>deleted()
                    .message("User deleted successfully")
                    .toResponseEntity();
        } catch (Exception e) {
            return ResponseWrapper.<String>notFound()
                    .message("Failed to delete user: " + e.getMessage())
                    .toResponseEntity();
        }
    }

    @GetMapping("/department/{department}")
    public ResponseEntity<ApiResponse<List<User>>> getUsersByDepartment(
            @PathVariable String department,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<User> userPage = userService.getUsersByDepartment(department, pageable);
        return ResponseWrapper.<List<User>>success()
                .data(userPage.getContent())
                .message("Users from " + department + " department retrieved successfully")
                .toResponseEntity();
    }
}