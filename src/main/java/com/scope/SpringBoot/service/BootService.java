package com.scope.SpringBoot.service;

import java.util.Optional;

import org.hibernate.bytecode.internal.bytebuddy.PrivateAccessorException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.scope.SpringBoot.model.Employee;
import com.scope.SpringBoot.repository.BootRepository;

@Service
public class BootService {
@Autowired
private BootRepository repo;
public void saveEmployee(Employee employee) {
	repo.save(employee);
}

public Iterable<Employee> getEmployees()
{
	return repo.findAll();
}

public Optional<Employee> getEmployeeById(int id)
{
	return repo.findById(id);
}

public Employee updateEmployee(Employee employee,int empid) 
{
	Employee emp=repo.findById(empid).orElse(null);
	emp.setEmpname(employee.getEmpname());
	emp.setJob(employee.getJob());
	emp.setSalary(employee.getSalary());
	return repo.save(emp);
}
}
