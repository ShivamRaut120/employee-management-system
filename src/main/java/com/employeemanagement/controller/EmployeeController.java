package com.employeemanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.employeemanagement.model.Employee;
import com.employeemanagement.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin("*")
public class EmployeeController {
	private final EmployeeService service;
	public EmployeeController(EmployeeService service) {
		this.service=service;
		
	}
    @GetMapping
    public List<Employee>getAllEmployees(){
    	return service.getAllEmployees();
    }  
    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
    	return service.saveEmployee(employee);
    }
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
    	return service.getEmployeeById(id);
    }
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id,@RequestBody Employee emp) {
    	return service.updateEmployee(id,emp);
    }
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
    	service.deleteEmployee(id);
    	return "Employee deleted withid :"+id;
    	}
    @GetMapping("/search")
    public List<Employee>searchEmployee(@RequestParam String name){
    	return service.searchEmployeeByName(name);
    }
}
