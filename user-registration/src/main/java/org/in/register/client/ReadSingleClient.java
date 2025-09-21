package org.in.register.client;

import org.in.register.dto.EmployeeDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name="user-read-single-record",url="http://host.docker.internal:9091")
public interface ReadSingleClient {
	@GetMapping("/getemployee/{id}")
	EmployeeDto getData(@PathVariable int id);
}
