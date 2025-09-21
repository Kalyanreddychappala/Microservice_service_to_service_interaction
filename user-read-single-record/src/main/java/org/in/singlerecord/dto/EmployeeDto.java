package org.in.singlerecord.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto {
	
	private int id;
	
	private String email;
	
	private int age;
	
	private String qual;

}
