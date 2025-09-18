package com.example.employeecrudapp.service;

import com.example.employeecrudapp.model.Employee;
import com.example.employeecrudapp.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    // Get all employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    
    // Get employee by ID
    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }
    
    // Get employee by email
    public Optional<Employee> getEmployeeByEmail(String email) {
        return employeeRepository.findByEmail(email);
    }
    
    // Get employees by department
    public List<Employee> getEmployeesByDepartment(String department) {
        return employeeRepository.findByDepartment(department);
    }
    
    // Get employees by first name containing
    public List<Employee> getEmployeesByFirstName(String firstName) {
        return employeeRepository.findByFirstNameContainingIgnoreCase(firstName);
    }
    
    // Get employees by last name containing
    public List<Employee> getEmployeesByLastName(String lastName) {
        return employeeRepository.findByLastNameContainingIgnoreCase(lastName);
    }
    
    // Get employees by salary range
    public List<Employee> getEmployeesBySalaryRange(Double minSalary, Double maxSalary) {
        return employeeRepository.findBySalaryBetween(minSalary, maxSalary);
    }
    
    // Get employees by department and salary range
    public List<Employee> getEmployeesByDepartmentAndSalaryRange(String department, Double minSalary, Double maxSalary) {
        return employeeRepository.findByDepartmentAndSalaryRange(department, minSalary, maxSalary);
    }
    
    // Create new employee
    public Employee createEmployee(Employee employee) {
        // Check if employee with same email already exists
        if (employeeRepository.existsByEmail(employee.getEmail())) {
            throw new RuntimeException("Employee with email " + employee.getEmail() + " already exists");
        }
        return employeeRepository.save(employee);
    }
    
    // Update existing employee
    public Employee updateEmployee(Long id, Employee employeeDetails) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);
        
        if (optionalEmployee.isPresent()) {
            Employee employee = optionalEmployee.get();
            
            // Check if email is being changed and if new email already exists
            if (!employee.getEmail().equals(employeeDetails.getEmail()) && 
                employeeRepository.existsByEmail(employeeDetails.getEmail())) {
                throw new RuntimeException("Employee with email " + employeeDetails.getEmail() + " already exists");
            }
            
            employee.setFirstName(employeeDetails.getFirstName());
            employee.setLastName(employeeDetails.getLastName());
            employee.setEmail(employeeDetails.getEmail());
            employee.setDepartment(employeeDetails.getDepartment());
            employee.setSalary(employeeDetails.getSalary());
            employee.setPhoneNumber(employeeDetails.getPhoneNumber());
            
            return employeeRepository.save(employee);
        } else {
            throw new RuntimeException("Employee not found with id " + id);
        }
    }
    
    // Delete employee by ID
    public void deleteEmployee(Long id) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);
        
        if (optionalEmployee.isPresent()) {
            employeeRepository.deleteById(id);
        } else {
            throw new RuntimeException("Employee not found with id " + id);
        }
    }
    
    // Check if employee exists by ID
    public boolean employeeExists(Long id) {
        return employeeRepository.existsById(id);
    }
    
    // Check if employee exists by email
    public boolean employeeExistsByEmail(String email) {
        return employeeRepository.existsByEmail(email);
    }
}
