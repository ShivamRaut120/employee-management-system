package com.employeemanagement.service;

import java.util.List;

import com.employeemanagement.model.Employee;

public interface EmployeeService {
	List<Employee>getAllEmployees();
	Employee getEmployeeById(Long id);
	Employee saveEmployee(Employee employee);
	Employee updateEmployee( Long id,Employee employee);
	void deleteEmployee(Long id);
	
	List<Employee> searchEmployeeByName(String name);

}
