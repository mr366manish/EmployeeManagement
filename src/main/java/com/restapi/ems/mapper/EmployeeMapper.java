

package com.restapi.ems.mapper;

import com.restapi.ems.dto.EmployeeDto;
import com.restapi.ems.entity.Employee;

public class EmployeeMapper {
	public static EmployeeDto mapToEmployeeDto(Employee employee) {
		return new EmployeeDto(
				employee.getId(),
				employee.getFirstName(),
				employee.getLastName(),
				employee.getEmail()
				);
		
	}
	
	public static Employee mapToEmployee(EmployeeDto employeeDto) {
	    Employee employee = new Employee();
	    employee.setId(employeeDto.getId());
	    employee.setFirstName(employeeDto.getFirstName());
	    employee.setLastName(employeeDto.getLastName());
	    employee.setEmail(employeeDto.getEmail());
	    return employee;
	}


}
