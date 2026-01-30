package com.example.WEBTRAK.service;

import com.example.WEBTRAK.dto.UserRequest;
import com.example.WEBTRAK.entity.User;
import com.example.WEBTRAK.entity.UserStatus;
import com.example.WEBTRAK.entity.UserType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface UserService {

    // 🔐 Admin creates user
    void createUser(UserRequest request);

    // 👤 Get user by database ID
    User getUserById(Long id);

    // 🎭 Get role of user
    String getUserRole(Long id);

    // 🔍 Find by email (used in login & profile)
    Optional<User> findByEmail(String email);

    User getUserByEmail(String email);

    // 🔍 Find by employee ID
    User getByEmployeeId(String employeeId);

    // ✏️ User updates own profile
    void updateProfile(String email, UserRequest request);

    // 📄 HR/Admin view all users with pagination
    Page<User> getAllUsers(Pageable pageable);

    // 🔎 HR/Admin search & filter users
    Page<User> searchUsers(String name, UserType type, UserStatus status, Pageable pageable);
}
