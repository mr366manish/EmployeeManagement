
package com.restapi.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restapi.ems.entity.Employee;




public interface EmployeeRepo extends JpaRepository<Employee, Long>{

}
