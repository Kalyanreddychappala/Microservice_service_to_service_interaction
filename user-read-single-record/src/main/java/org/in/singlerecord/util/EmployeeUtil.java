package org.in.singlerecord.util;

import org.in.singlerecord.dto.EmployeeDto;
import org.in.singlerecord.entity.Employee;
import org.springframework.beans.BeanUtils;

public class EmployeeUtil {

	public static Employee convertToEntity(EmployeeDto dto) {
		Employee emp=new Employee();
		BeanUtils.copyProperties(dto, emp);
		return emp;
	}

	
	public static EmployeeDto convertToDto(Employee emp) {
		EmployeeDto dto=new EmployeeDto();
		BeanUtils.copyProperties(emp, dto);
		return dto;
	}
	
}

