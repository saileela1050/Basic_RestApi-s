package com.employee_managements.mapper;

import com.employee_managements.dto.EmployeeRequestDTO;
import com.employee_managements.dto.EmployeeResponseDTO;
import com.employee_managements.entity.Employee;

public class EmployeeMapper {


    //dto to entity

    public static Employee toEntity(EmployeeRequestDTO employeeRequestDTO){

        Employee employee=new Employee();
        employee.setName(employeeRequestDTO.getName());
        employee.setEmail(employeeRequestDTO.getEmail());
       // employee.setDepartment(employeeRequestDTO.getDepartment());
        employee.setSalary(employeeRequestDTO.getSalary());
        return employee;

    }

// entity to dto
    public static EmployeeResponseDTO toDto(Employee employee){

        EmployeeResponseDTO employeeResponseDTO=new EmployeeResponseDTO();
        employeeResponseDTO.setId(employee.getId());
        employeeResponseDTO.setName(employee.getName());
        employeeResponseDTO.setEmail(employee.getEmail());
        employeeResponseDTO.setDepartment(employee.getDepartment().getName());
        employeeResponseDTO.setSalary(employee.getSalary());
        return employeeResponseDTO;

    }
}
