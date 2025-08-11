package com.taxievatech.service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import com.taxievatech.dto.EmployeeDto;
import com.taxievatech.entity.Employee;
import com.taxievatech.entity.Role;
import com.taxievatech.repository.EmployeeRepository;
import com.taxievatech.rest.RestCalls;
import com.taxievatech.utils.EmpAccDetl;

@Service
public class EmployeeService {

	@Autowired
	private ModelMapper mapper;

	@Autowired
	private RoleService roleService;

	@Autowired
	private EmployeeRepository empRepo;

	@Autowired
	private RestCalls restCalls;

	
	@PreAuthorize("hasRole('MANAGER')")
	public EmployeeDto addEmployeeDto(EmployeeDto dto) {
		Employee emp = new Employee();
		emp.setAge(dto.getAge());
		emp.setDept(dto.getDept());
		emp.setName(dto.getName());
		String role = dto.getRole().getRole();
		Role roleByRole = this.roleService.findRoleByRole(role);
		emp.setRole(roleByRole);
		Employee save = this.empRepo.save(emp);
		EmployeeDto savedEmpDto = this.mapper.map(save, EmployeeDto.class);
		return savedEmpDto;
	}

	@PreAuthorize("hasRole('MANAGER') or ((hasRole('EMPLOYEE') and #id == principal.id))")
	public EmployeeDto findEmployeeById(int id) {
		CompletableFuture<Optional<Employee>> employeeFuture = CompletableFuture
				.supplyAsync(() -> empRepo.findById(id));
		CompletableFuture<ResponseEntity<EmpAccDetl>> accountFuture = CompletableFuture
				.supplyAsync(() -> restCalls.getEmpAccountDetails());
		CompletableFuture.allOf(employeeFuture, accountFuture).join();
		Optional<Employee> emp = employeeFuture.join();
		EmployeeDto dto = mapper.map(emp.get(), EmployeeDto.class);
		dto.setEmpAccDetl(accountFuture.join().getBody());
		return dto;
	}

	public Employee findByName(String name) {
		Employee byName = this.empRepo.findByName(name);
		return byName;
	}

	@PreAuthorize("hasRole('MANAGER')")
	public List<EmployeeDto> getAllEmployee() {
		List<Employee> all = this.empRepo.findAll();
		return all.stream().map(emp -> {
			EmployeeDto dto = this.mapper.map(emp, EmployeeDto.class);
			ResponseEntity<EmpAccDetl> empAccountDetails = restCalls.getEmpAccountDetails();
			dto.setEmpAccDetl(empAccountDetails.getBody());
			return dto;
		}).collect(Collectors.toList());
	}

}
