package com.taxievatech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taxievatech.dto.EmployeeDto;
import com.taxievatech.entity.Employee;
import com.taxievatech.exception.UserExceptions;
import com.taxievatech.security.JWTUtility;
import com.taxievatech.service.EmployeeService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private JWTUtility jWTUtility;

	@Autowired
	private EmployeeService empService;

	@GetMapping("/get-token")
	public ResponseEntity<String> getAuthToken(@RequestBody EmployeeDto dto) {
		Employee byName = this.empService.findByName(dto.getName());
		if (byName == null) {
			throw new UserExceptions("User not found with " + dto.getName() + " ...!");
		}
		String token = this.jWTUtility.generateToken(byName);
		return new ResponseEntity<String>(token, HttpStatus.OK);
	}

}
