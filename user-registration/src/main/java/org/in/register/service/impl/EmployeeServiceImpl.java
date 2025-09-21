package org.in.register.service.impl;

import org.in.register.client.ReadSingleClient;
import org.in.register.dto.EmployeeDto;
import org.in.register.repo.EmployeeRepository;
import org.in.register.service.EmployeeService;
import org.in.register.util.EmployeeUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	private EmployeeRepository repo;
	@Autowired
	private RestTemplate restTemplate;
	@Autowired
	private ReadSingleClient readSingleClient;
	@Override
	public EmployeeDto add(EmployeeDto dto) {
		/*
		 * if(repo.findById(dto.getId()).isPresent()) { throw new
		 * RuntimeException("Employee Details already Existed: "+dto.getId()); }
		 * 
		 */
	
		EmployeeDto search=null;
		try {
			//search=restTemplate.getForObject("http://host.docker.internal:9091/getemployee/"+dto.getId(), EmployeeDto.class);
			search=readSingleClient.getData(dto.getId());
		}catch(Exception e) {
			 // Just log, don’t throw
	        System.out.println("Lookup service unavailable, continuing with DB save: " + e.getMessage());
		}
		if(search!=null) {
			throw new RuntimeException("Employee Details already Existed: "+dto.getId());
		}
		
		return EmployeeUtil.convertToDto(repo.save(EmployeeUtil.convertToEntity(dto)));
		
		
	}

}
