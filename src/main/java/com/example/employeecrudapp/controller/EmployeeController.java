package com.example.employeecrudapp.controller;

import com.example.employeecrudapp.model.Employee;
import com.example.employeecrudapp.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {
    
    @Autowired
    private EmployeeService employeeService;
    
    // Get all employees
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }
    
    // Get employee by ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        Optional<Employee> employee = employeeService.getEmployeeById(id);
        return employee.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }
    
    // Get employee by email
    @GetMapping("/email/{email}")
    public ResponseEntity<Employee> getEmployeeByEmail(@PathVariable String email) {
        Optional<Employee> employee = employeeService.getEmployeeByEmail(email);
        return employee.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }
    
    // Get employees by department
    @GetMapping("/department/{department}")
    public ResponseEntity<List<Employee>> getEmployeesByDepartment(@PathVariable String department) {
        List<Employee> employees = employeeService.getEmployeesByDepartment(department);
        return ResponseEntity.ok(employees);
    }
    
    // Get employees by first name containing
    @GetMapping("/search/firstname")
    public ResponseEntity<List<Employee>> getEmployeesByFirstName(@RequestParam String firstName) {
        List<Employee> employees = employeeService.getEmployeesByFirstName(firstName);
        return ResponseEntity.ok(employees);
    }
    
    // Get employees by last name containing
    @GetMapping("/search/lastname")
    public ResponseEntity<List<Employee>> getEmployeesByLastName(@RequestParam String lastName) {
        List<Employee> employees = employeeService.getEmployeesByLastName(lastName);
        return ResponseEntity.ok(employees);
    }
    
    // Get employees by salary range
    @GetMapping("/search/salary")
    public ResponseEntity<List<Employee>> getEmployeesBySalaryRange(
            @RequestParam Double minSalary, 
            @RequestParam Double maxSalary) {
        List<Employee> employees = employeeService.getEmployeesBySalaryRange(minSalary, maxSalary);
        return ResponseEntity.ok(employees);
    }
    
    // Get employees by department and salary range
    @GetMapping("/search/department-salary")
    public ResponseEntity<List<Employee>> getEmployeesByDepartmentAndSalaryRange(
            @RequestParam String department,
            @RequestParam Double minSalary, 
            @RequestParam Double maxSalary) {
        List<Employee> employees = employeeService.getEmployeesByDepartmentAndSalaryRange(department, minSalary, maxSalary);
        return ResponseEntity.ok(employees);
    }
    
    // Create new employee
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@Valid @RequestBody Employee employee) {
        try {
            Employee createdEmployee = employeeService.createEmployee(employee);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdEmployee);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    // Update existing employee
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @Valid @RequestBody Employee employeeDetails) {
        try {
            Employee updatedEmployee = employeeService.updateEmployee(id, employeeDetails);
            return ResponseEntity.ok(updatedEmployee);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    // Delete employee by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        try {
            employeeService.deleteEmployee(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    // Check if employee exists by ID
    @GetMapping("/exists/{id}")
    public ResponseEntity<Boolean> employeeExists(@PathVariable Long id) {
        boolean exists = employeeService.employeeExists(id);
        return ResponseEntity.ok(exists);
    }
    
    // Check if employee exists by email
    @GetMapping("/exists/email/{email}")
    public ResponseEntity<Boolean> employeeExistsByEmail(@PathVariable String email) {
        boolean exists = employeeService.employeeExistsByEmail(email);
        return ResponseEntity.ok(exists);
    }
}
