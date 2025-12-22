package com.security.demo.Controller;

import com.security.demo.Dto.Request.UserRequest;
import com.security.demo.Dto.Response.UserResponse;
import com.security.demo.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/")
    ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest userRequest) {
        UserResponse userResponse = userService.CreateUser(userRequest);
        return ResponseEntity.ok(userResponse);
    }

    @GetMapping("/")
    ResponseEntity<Page<UserResponse>> getAllUsers(@RequestParam int page, @RequestParam int size) {
        Page<UserResponse> users = userService.getAll(page, size);
        return ResponseEntity.ok(users);
    }
}
