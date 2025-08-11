package com.taxievatech.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.taxievatech.dto.RoleDto;
import com.taxievatech.entity.Role;
import com.taxievatech.repository.RoleRepo;

@Service
public class RoleService {

	@Autowired
	private RoleRepo roleRepo;

	@Autowired
	private ModelMapper mapper;

	public RoleDto addRole(RoleDto dto) {
		Role role = new Role();
		role.setRole(dto.getRole());
		Role save = this.roleRepo.save(role);
		RoleDto map = this.mapper.map(save, RoleDto.class);
		return map;
	}
	
	public Role findRoleByRole(String role) {
		Role roleByRole = this.roleRepo.findRoleByRole(role);
		return roleByRole;
	}
}
