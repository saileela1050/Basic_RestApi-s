package com.employee_managements.service;


import com.employee_managements.dto.EmployeeRequestDTO;
import com.employee_managements.dto.EmployeeResponseDTO;
import com.employee_managements.entity.Department;
import com.employee_managements.entity.Employee;
import com.employee_managements.exception.ResourceNotFoundException;
import com.employee_managements.mapper.EmployeeMapper;
import com.employee_managements.repository.DepartmentRepository;
import com.employee_managements.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO employeeRequestDTO){

        Employee employee= EmployeeMapper.toEntity(employeeRequestDTO);
        Employee savedEmployee=employeeRepository.save(employee);

        return EmployeeMapper.toDto(savedEmployee);
    }

    public List<EmployeeResponseDTO> getAllEmployees() {
        return employeeRepository.findAll().stream().map(EmployeeMapper::toDto).toList();
    }

    public EmployeeResponseDTO getEmployeeById(Long id) {
        Employee employee=employeeRepository.findById(id).
                orElseThrow(()->new ResourceNotFoundException("employee not found:" +id));
        return EmployeeMapper.toDto(employee);
    }

    public EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO employeeRequestDTO) {

        Employee employee=employeeRepository.
                findById(id).orElseThrow(()->new ResourceNotFoundException("employee not found:"+id));

        employee.setName(employeeRequestDTO.getName());
        employee.setEmail(employeeRequestDTO.getEmail());
       employee.setDepartment(getDepartment(employeeRequestDTO.getDepartmentId()));
        employee.setSalary(employeeRequestDTO.getSalary());

       Employee updatEmployee=employeeRepository.save(employee);
        return EmployeeMapper.toDto(updatEmployee);
    }

    public void deleteEmployee(Long id) {

        Employee employee=employeeRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException("employee not found:"+id));

        employeeRepository.delete(employee);
    }

    public Page<EmployeeResponseDTO> getEmployees(int page, int size, String sortBy, String direction) {
        Sort sort=direction.equalsIgnoreCase("desc")? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable= PageRequest.of(page,size,sort);
        return employeeRepository.findAll(pageable).map(EmployeeMapper::toDto);
    }

    public List<EmployeeResponseDTO> getEmployeesByDepartment(String department) {
        return employeeRepository.findByDepartment(department).stream().map(EmployeeMapper::toDto).toList();
    }

    public List<EmployeeResponseDTO> searchEmployeesByName(String name) {
        return employeeRepository.findByNameContainingIgnoreCase(name).stream().map(EmployeeMapper::toDto).toList();
    }

    public List<EmployeeResponseDTO> salaryGreaterThanOrEqual(Double salary) {
        return employeeRepository.salaryGreaterThanEqual(salary).stream().map(EmployeeMapper::toDto).toList();
    }

    private Department getDepartment(Long departmentId){
        return departmentRepository.findById(departmentId).orElseThrow(()->
                new ResourceNotFoundException("department not found" +departmentId));
    }
}
