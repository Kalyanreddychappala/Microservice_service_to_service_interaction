package org.in.register.service.impl;

import org.in.register.client.ReadSingleClient;
import org.in.register.dto.EmployeeDto;
import org.in.register.repo.EmployeeRepository;
import org.in.register.service.EmployeeService;
import org.in.register.util.EmployeeUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	private EmployeeRepository repo;
	@Autowired
	private RestTemplate restTemplate;
	@Autowired
	private ReadSingleClient readSingleClient;
	@Autowired
	private WebClient webClient;
	
	@Override
	public EmployeeDto add(EmployeeDto dto) {
		//normal method
		
		/*
		 * if(repo.findById(dto.getId()).isPresent()) { throw new
		 * RuntimeException("Employee Details already Existed: "+dto.getId()); }
		 * 
		 */
		
		//just create webclient with base url-->step-3
		//final WebClient webClient=WebClient.create("http://host.docker.internal:9091");
		
		//create empty web client-->step-4
		//final WebClient webClient=WebClient.create();
	
		EmployeeDto search=null;
		try {
			//-->step-1	
		  //search=restTemplate.getForObject("http://host.docker.internal:9091/getemployee/"+dto.getId(), EmployeeDto.class);

			
			//-->step-2		
			//search=readSingleClient.getData(dto.getId());
			
			
			//step-->3
			/*
			 * search=webClient.get() .uri("/getemployee/{id}",dto.getId()) .retrieve()
			 * .bodyToMono(EmployeeDto.class) .block(); //blocking call since repo is jpa
			 */
			
			//step-->4
			/*
			 * search=webClient.get()
			 * .uri("http://host.docker.internal:9091/getemployee/{id}",dto.getId())
			 * .retrieve() .bodyToMono(EmployeeDto.class) .block();
			 */
			
			
			search=webClient.get()
					.uri("/getemployee/{id}",dto.getId())
					.retrieve()
					.bodyToMono(EmployeeDto.class).block();
			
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
