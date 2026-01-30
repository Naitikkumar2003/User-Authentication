package com.example.WEBTRAK.service.Impl;

import com.example.WEBTRAK.dto.UserRequest;
import com.example.WEBTRAK.entity.Role;
import com.example.WEBTRAK.entity.User;
import com.example.WEBTRAK.entity.UserStatus;
import com.example.WEBTRAK.entity.UserType;
import com.example.WEBTRAK.repository.RoleRepository;
import com.example.WEBTRAK.repository.UserRepository;
import com.example.WEBTRAK.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // 🔐 Admin creates user
    @Override
    public void createUser(UserRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        if (userRepository.existsByEmployeeId(request.getEmployeeId())) {
            throw new RuntimeException("Employee ID already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setEmployeeId(request.getEmployeeId());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEnabled(true);

        user.setUserType(UserType.EMPLOYEE);
        user.setStatus(UserStatus.ACTIVE);

        Role defaultRole = roleRepository.findByName("ROLE_EMPLOYEE")
                .orElseThrow(() -> new RuntimeException("Default role not found"));

        user.setRoles(Collections.singleton(defaultRole));

        userRepository.save(user);
    }


    // 👤 Get by ID
    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // 🎭 Get role of user
    @Override
    public String getUserRole(Long id) {
        User user = getUserById(id);
        return user.getRoles().stream()
                .findFirst()
                .map(Role::getName)
                .orElse("ROLE_EMPLOYEE");
    }

    // 🔍 Find by email
    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public User getUserByEmail(String email) {
        return findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // 🔍 Find by employee ID
    @Override
    public User getByEmployeeId(String employeeId) {
        return userRepository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // ✏️ Update own profile
    @Override
    public void updateProfile(String email, UserRequest request) {
        User user = getUserByEmail(email);

        user.setName(request.getName());
        user.setEmployeeId(request.getEmployeeId());

        userRepository.save(user);
    }

    // 📄 HR/Admin paginated list
    @Override
    public Page<User> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    // 🔎 HR/Admin search & filter
    @Override
    public Page<User> searchUsers(String name, UserType type, UserStatus status, Pageable pageable) {
        return userRepository.findByNameContainingIgnoreCaseAndUserTypeAndStatus(
                name, type, status, pageable);
    }
}
