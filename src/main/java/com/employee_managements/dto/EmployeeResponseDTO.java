package com.employee_managements.dto;

import lombok.Data;

@Data
public class EmployeeResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String department;
    private Long departmentId;
    private Double salary;


}
