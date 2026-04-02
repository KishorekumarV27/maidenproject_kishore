package com.example.maidenproject_kishore.repository;

import com.example.maidenproject_kishore.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}


//That's it! No code needed inside the interface — Spring Boot automatically gives you the ability to fetch data just by extending `JpaRepository`.
// What is a Repository?
//Database → Repository → Controller → HTML page