package com.role.role_based.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.role.role_based.model.Role;

public interface RoleRepository extends JpaRepository<Role, String> {
    
}
