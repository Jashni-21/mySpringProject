package com.scope.SpringBoot.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.scope.SpringBoot.model.Employee;
@Repository
public interface BootRepository extends CrudRepository<Employee, Integer> {
	

}
