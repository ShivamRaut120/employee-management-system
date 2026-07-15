package com.employeemanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.employeemanagement.model.Employee;
import com.employeemanagement.repository.EmployeeRepository;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	private final EmployeeRepository repo;
	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		this.repo=employeeRepository;
	}

	@Override
	public List<Employee> getAllEmployees() {
		
		return repo.findAll() ;
	}

	@Override
	public Employee getEmployeeById(Long id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	@Override
	public Employee saveEmployee(Employee employee) {

	    if (repo.existsByEmail(employee.getEmail())) {
	        throw new RuntimeException("Email already exists.");
	    }

	    if (repo.existsByPhone(employee.getPhone())) {
	        throw new RuntimeException("Phone number already exists.");
	    }

	    return repo.save(employee);
	}

	@Override
	public Employee updateEmployee(Long id, Employee employee) {
		
		employee.setId(id);
		return repo.save(employee);
	}

	@Override
	public void deleteEmployee(Long id) {
		repo.deleteById(id);

	}
	@Override
	public List<Employee>searchEmployeeByName(String name){
		return repo.findByNameContainingIgnoreCase(name);
	}

}
