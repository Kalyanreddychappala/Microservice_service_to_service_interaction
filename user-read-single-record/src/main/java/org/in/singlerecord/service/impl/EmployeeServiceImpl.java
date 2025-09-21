package org.in.singlerecord.service.impl;

import org.in.singlerecord.dto.EmployeeDto;
import org.in.singlerecord.repo.EmployeeRepository;
import org.in.singlerecord.service.EmployeeService;
import org.in.singlerecord.util.EmployeeUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeRepository repo;
	@Override
	public EmployeeDto read(int id) {
		if(repo.findById(id).isEmpty()) {
			throw new RuntimeException("Employee not Existed: "+id);
		}
		
		return EmployeeUtil.convertToDto(repo.findById(id).get());
	}

}
