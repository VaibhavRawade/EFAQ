package com.eFaq.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eFaq.entity.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {

	Page<Role> findByRoleNameContainingIgnoreCase(String name, Pageable pageable);
}
