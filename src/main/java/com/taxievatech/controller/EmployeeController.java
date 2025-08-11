package com.taxievatech.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.taxievatech.dto.EmployeeDto;
import com.taxievatech.service.EmployeeService;

@RestController
@RequestMapping("/emp")
public class EmployeeController {

	@Autowired
	private EmployeeService empService;

	@PostMapping("/add-emp")
	public ResponseEntity<EmployeeDto> addEmployee(@RequestBody EmployeeDto dto) {
		EmployeeDto employeeDto = this.empService.addEmployeeDto(dto);
		return new ResponseEntity<EmployeeDto>(employeeDto, HttpStatus.CREATED);
	}

	@GetMapping("/get-emp/{id}")
	public ResponseEntity<EmployeeDto> getEmployee(@PathVariable int id) {
		EmployeeDto employeeById = this.empService.findEmployeeById(id);
		return new ResponseEntity<EmployeeDto>(employeeById, HttpStatus.OK);
	}

	@GetMapping("/get-all-emp")
	public ResponseEntity<List<EmployeeDto>> getMethodName() {
		List<EmployeeDto> allEmployee = this.empService.getAllEmployee();
		return new ResponseEntity<List<EmployeeDto>>(allEmployee, HttpStatus.OK);
	}
	
	/////

}
