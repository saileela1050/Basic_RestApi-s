package com.employee_managements.repository;

import com.employee_managements.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    List<Employee> findByNameContainingIgnoreCase(String name);

    //List<Employee> findByDepartment(String department);

    //jpql query
//    @Query("SELECT e FROM Employee e WHERE e.department=:department")
//    List<Employee> findByDepartment(@Param("department")String department);

    //native query
    @Query(value = "SELECT * FROM employees WHERE department=:department",nativeQuery = true)
    List<Employee> findByDepartment(@Param("department") String department);



    //List<Employee> salaryGreaterThanEqual(Double salary);

    //jpql query
    @Query("SELECT e FROM Employee e where e.salary>:salary")
    List<Employee> salaryGreaterThanEqual(@Param("salary") Double salary);

// native query
//    @Query(value = "SELECT * FROM employees WHERE salary>:salary",nativeQuery = true)
//    List<Employee> salaryGreaterThanEqual(@Param("salary") Double salary);
//

}
