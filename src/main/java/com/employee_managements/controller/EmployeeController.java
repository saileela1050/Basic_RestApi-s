package com.employee_managements.controller;

import com.employee_managements.dto.EmployeeRequestDTO;
import com.employee_managements.dto.EmployeeResponseDTO;
import com.employee_managements.service.EmployeeService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> createEmployee(@Valid @RequestBody EmployeeRequestDTO employeeRequestDTO){

        EmployeeResponseDTO employeeResponseDTO=employeeService.createEmployee(employeeRequestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(employeeResponseDTO);
    }


    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees(){
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(@PathVariable Long id){
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(@PathVariable Long id,@RequestBody EmployeeRequestDTO employeeRequestDTO){
        return ResponseEntity.ok(employeeService.updateEmployee(id,employeeRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployees(@PathVariable Long id){

       employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/page")
    public ResponseEntity<Page<EmployeeResponseDTO>> getEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ){

        return ResponseEntity.ok(employeeService.getEmployees(page,size,sortBy,direction));
    }

    @GetMapping("/department")
    public ResponseEntity<List<EmployeeResponseDTO>> getByDepartment(
            @RequestParam String department){
        return ResponseEntity.ok(employeeService.getEmployeesByDepartment(department));
    }

    @GetMapping("/search")
    public ResponseEntity<List<EmployeeResponseDTO>> searchByName(@RequestParam String name){
        return ResponseEntity.ok(employeeService.searchEmployeesByName(name));
    }

    @GetMapping("/salary")
    public ResponseEntity<List<EmployeeResponseDTO>> salaryGreaterThan(@RequestParam Double salary){
        return ResponseEntity.ok(employeeService.salaryGreaterThanOrEqual(salary));
    }

}
