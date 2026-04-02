package com.example.maidenproject_kishore.repository;

import com.example.maidenproject_kishore.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}