package com.taxievatech.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taxievatech.entity.Role;

public interface RoleRepo extends JpaRepository<Role, Integer>{

	public Role findRoleByRole(String role);
	
}
