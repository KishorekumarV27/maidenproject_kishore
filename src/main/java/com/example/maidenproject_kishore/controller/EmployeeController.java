package com.example.maidenproject_kishore.controller;

import com.example.maidenproject_kishore.model.Employee;
import com.example.maidenproject_kishore.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    @Autowired
    EmployeeRepository employeeRepository;

    // SAVE employee
    @PostMapping("/save")
    public String saveEmployee(@RequestBody Employee employee) {
        employeeRepository.save(employee);
        return "Employee saved successfully!";
    }

    // LIST all employees
    @GetMapping("/list")
    public List<Employee> listEmployees() {
        return employeeRepository.findAll();
    }
}

/*
MY NOTES:-

        | Annotation | Meaning |
        | `@RestController` | This Controller returns data (JSON), not HTML pages |
        | `@RequestMapping("/api/employee")` | All URLs in this class start with `/api/employee` |
        | `@PostMapping("/save")` | handles saving — URL is `/api/employee/save` |
        | `@GetMapping("/list")` | handles listing — URL is `/api/employee/list` |
        | `@RequestBody` | takes the JSON data sent from Swagger and converts it to a Java object |

*/
