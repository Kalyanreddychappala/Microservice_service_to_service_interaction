package org.in.singlerecord.controller;

import org.in.singlerecord.dto.EmployeeDto;
import org.in.singlerecord.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	@Autowired
	private EmployeeService service;
	@GetMapping("/getemployee/{id}")
	public ResponseEntity<EmployeeDto> search(@PathVariable int id){
		
		EmployeeDto response=service.read(id);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
}
