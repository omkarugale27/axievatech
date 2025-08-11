package com.taxievatech.dto;

import com.taxievatech.utils.EmpAccDetl;

import jakarta.persistence.Embedded;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {
	private int id;
	private String name;
	private int age;
	private String dept;
	private RoleDto role;
	@Embedded
	private EmpAccDetl empAccDetl;
}
