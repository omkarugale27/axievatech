package com.taxievatech.rest;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import com.taxievatech.utils.EmpAccDetl;


@FeignClient(name = "axievatechsalary",url = "localhost:8082")
public interface RestCalls {
	
	@GetMapping("/salary/emp-acc")
	public ResponseEntity<EmpAccDetl> getEmpAccountDetails();
	
	
}
