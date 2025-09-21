package org.in.register.util;

import org.in.register.dto.EmployeeDto;
import org.in.register.entity.Employee;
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

