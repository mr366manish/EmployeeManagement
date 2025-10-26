
package com.restapi.ems.service;







import java.util.List;

import org.springframework.stereotype.Service;

import com.restapi.ems.dto.EmployeeDto;
@Service

public interface EmployeeService {

EmployeeDto createEmployee(EmployeeDto employeeDto);

EmployeeDto getEmployeeById(Long employeeId);

List<EmployeeDto> getAllEmployee();

EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee);

void deleteEmployee(Long employeeId);

	
	
}
