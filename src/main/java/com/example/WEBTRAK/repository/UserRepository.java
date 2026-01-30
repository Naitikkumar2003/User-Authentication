package com.example.WEBTRAK.repository;

import com.example.WEBTRAK.entity.User;
import com.example.WEBTRAK.entity.UserStatus;
import com.example.WEBTRAK.entity.UserType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // 🔍 Find user by email
    Optional<User> findByEmail(String email);

    // 🔍 Find user by employee ID
    Optional<User> findByEmployeeId(String employeeId);

    // ✅ Check if email already exists
    boolean existsByEmail(String email);

    // ✅ Check if employee ID already exists
    boolean existsByEmployeeId(String employeeId);

    // 📄 HR/Admin: Get all users with pagination
    Page<User> findAll(Pageable pageable);

    // 🔎 HR/Admin: Search & filter users
    Page<User> findByNameContainingIgnoreCaseAndUserTypeAndStatus(
            String name,
            UserType userType,
            UserStatus status,
            Pageable pageable
    );

}
