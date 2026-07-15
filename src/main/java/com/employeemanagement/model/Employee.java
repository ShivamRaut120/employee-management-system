package com.employeemanagement.model;

import java.time.LocalDate;


import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="employees")
public class Employee {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private  Long id;
	private String name;
	@Column(unique = true, nullable = false)
	private String email;
	@Column(unique=true,nullable=false)
	private String phone;
	private String department;
	private double salary;
	@DateTimeFormat(pattern="yyyy-MM-dd")
	private LocalDate joiningDate;

}
