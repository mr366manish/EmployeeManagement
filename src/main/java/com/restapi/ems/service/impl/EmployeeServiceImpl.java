package com.restapi.ems.service.impl;



import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.restapi.ems.dto.EmployeeDto;
import com.restapi.ems.entity.Employee;
import com.restapi.ems.exception.ResourseNotFoundException;
import com.restapi.ems.mapper.EmployeeMapper;
import com.restapi.ems.repository.EmployeeRepo;
import com.restapi.ems.service.EmployeeService;

import lombok.AllArgsConstructor;



@Service
@AllArgsConstructor

public  class EmployeeServiceImpl implements EmployeeService{

	@Autowired
	private EmployeeRepo employeeRepo;
	
	@Override
	public EmployeeDto createEmployee(EmployeeDto employeeDto) {
		com.restapi.ems.entity.Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
		com.restapi.ems.entity.Employee savedEmployee = employeeRepo.save(employee);
		return EmployeeMapper.mapToEmployeeDto(savedEmployee);
		
	}

	public EmployeeServiceImpl(EmployeeRepo employeeRepo) {
		super();
		this.employeeRepo = employeeRepo;
	}

	@Override
	public EmployeeDto getEmployeeById(Long employeeId) {
		Employee employee =	employeeRepo.findById(employeeId)
				.orElseThrow(()-> new ResourseNotFoundException("Employee is not exists with given id :" + employeeId));
				return EmployeeMapper.mapToEmployeeDto(employee);
	}

	@Override
	public List<EmployeeDto> getAllEmployee() {
		List<Employee> employees = employeeRepo.findAll();
		return employees.stream().map((employee)-> EmployeeMapper.mapToEmployeeDto(employee))
				.collect(Collectors.toList());
	
	}

	@Override
	public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee) {
		Employee employee = 	employeeRepo.findById(employeeId).orElseThrow(
				()-> new ResourseNotFoundException("Employee is Not Exists with given id:" + employeeId)
				);
		
		employee.setFirstName(updatedEmployee.getFirstName());
		employee.setLastName(updatedEmployee.getLastName());
		employee.setEmail(updatedEmployee.getEmail());
		
	Employee updatedEmployeeObj = 	employeeRepo.save(employee);
		return EmployeeMapper.mapToEmployeeDto(updatedEmployeeObj);

	}

	@SuppressWarnings("unused")
	@Override
	public void deleteEmployee(Long employeeId) {
		Employee employee = 	employeeRepo.findById(employeeId).orElseThrow(
				()-> new ResourseNotFoundException("Employee is Not Exists with given id:" + employeeId)
				);
		employeeRepo.deleteById(employeeId);

		
	}

	

	
	
}
