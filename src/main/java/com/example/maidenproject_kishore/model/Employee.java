package com.example.maidenproject_kishore.model;

import jakarta.persistence.*;

@Entity
@Table(name = "mst_Employee_API")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Emp_Id")
    private Long employeeId;

    @Column(name = "Emp_Name")
    private String employeeName;

    @ManyToOne
    //means many employees can belong to one department. This links Employee to your existing Department table automatically!
    @JoinColumn(name = "Dept_Id") //foreign key column should be used here
    private Department department;

    // Getters and Setters
    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }

    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
}