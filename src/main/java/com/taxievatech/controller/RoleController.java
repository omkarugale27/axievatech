package com.taxievatech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taxievatech.dto.RoleDto;
import com.taxievatech.service.RoleService;

@RestController
@RequestMapping("/role")
public class RoleController {

	@Autowired
	private RoleService roleService;

	@PostMapping("/add-role")
	public ResponseEntity<RoleDto> postMethodName(@RequestBody RoleDto entity) {
		RoleDto role = this.roleService.addRole(entity);
		return new ResponseEntity<RoleDto>(role, HttpStatus.CREATED);
	}

}
