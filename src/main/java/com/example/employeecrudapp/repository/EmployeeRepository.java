package com.example.employeecrudapp.repository;

import com.example.employeecrudapp.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    // Find employee by email
    Optional<Employee> findByEmail(String email);
    
    // Find employees by department
    List<Employee> findByDepartment(String department);
    
    // Find employees by first name containing (case insensitive)
    List<Employee> findByFirstNameContainingIgnoreCase(String firstName);
    
    // Find employees by last name containing (case insensitive)
    List<Employee> findByLastNameContainingIgnoreCase(String lastName);
    
    // Find employees by salary range
    List<Employee> findBySalaryBetween(Double minSalary, Double maxSalary);
    
    // Custom query to find employees by department and salary range
    @Query("SELECT e FROM Employee e WHERE e.department = :department AND e.salary BETWEEN :minSalary AND :maxSalary")
    List<Employee> findByDepartmentAndSalaryRange(@Param("department") String department, 
                                                  @Param("minSalary") Double minSalary, 
                                                  @Param("maxSalary") Double maxSalary);
    
    // Check if employee exists by email
    boolean existsByEmail(String email);
}
