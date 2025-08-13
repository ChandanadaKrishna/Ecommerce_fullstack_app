package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.ERole;
import com.example.entity.Role;

public interface RolesRepository extends JpaRepository<Role, Integer>{
	public Role findByRoleName(ERole rolename);
}
