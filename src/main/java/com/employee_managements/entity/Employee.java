package com.employee_managements.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true ,nullable = false)
    private String email;

    //private String department;

    @ManyToOne
    @JoinColumn(name="department_id")
    private Department department;

    private Double salary;

    @OneToOne(mappedBy = "employee")
    private EmployeeIdCard employeeIdCard;



}
