package com.example.WEBTRAK.controller;

import com.example.WEBTRAK.dto.UserRequest;
import com.example.WEBTRAK.entity.User;
import com.example.WEBTRAK.entity.UserStatus;
import com.example.WEBTRAK.entity.UserType;
import com.example.WEBTRAK.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 🔐 Admin creates user
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public String createUser(@RequestBody UserRequest request) {
        userService.createUser(request);
        return "User created successfully";
    }

    // 🔍 Get user by email
    @GetMapping("/email/{email}")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public User getByEmail(@PathVariable String email) {
        return userService.getUserByEmail(email);
    }

    // 🔍 Get user by employee ID
    @GetMapping("/employee/{empId}")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public User getByEmployeeId(@PathVariable String empId) {
        return userService.getByEmployeeId(empId);
    }

    // 👤 Logged-in user profile
    @GetMapping("/me")
    public User getMyProfile(Authentication authentication) {
        return userService.getUserByEmail(authentication.getName());
    }

    // ✏️ Update own profile
    @PutMapping("/me")
    public String updateMyProfile(@RequestBody UserRequest request,
                                  Authentication authentication) {
        userService.updateProfile(authentication.getName(), request);
        return "Profile updated";
    }

    // 📄 HR/Admin: View all users (pagination)
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public Page<User> getAllUsers(Pageable pageable) {
        return userService.getAllUsers(pageable);
    }

    // 🔎 HR/Admin: Search & filter users
    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public Page<User> searchUsers(
            @RequestParam String name,
            @RequestParam UserType type,
            @RequestParam UserStatus status,
            Pageable pageable) {

        return userService.searchUsers(name, type, status, pageable);
    }
}
