package org.in.register.controller;

import org.in.register.dto.EmployeeDto;
import org.in.register.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	@Autowired
	private EmployeeService service;
	@PostMapping("/employee")
	public ResponseEntity<EmployeeDto> add(@RequestBody EmployeeDto dto){
		
		EmployeeDto response=service.add(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
}
