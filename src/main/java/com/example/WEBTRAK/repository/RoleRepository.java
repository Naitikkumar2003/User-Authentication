package com.example.WEBTRAK.repository;

import com.example.WEBTRAK.entity.Role;
import com.example.WEBTRAK.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Long> {

    Optional<Role> findByName(String name);


}
