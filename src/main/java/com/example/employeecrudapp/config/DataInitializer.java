package com.example.employeecrudapp.config;

import com.example.employeecrudapp.model.Employee;
import com.example.employeecrudapp.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Create sample employees
        Employee employee1 = new Employee("John", "Doe", "john.doe@example.com", "Engineering", 75000.0, "555-0101");
        Employee employee2 = new Employee("Jane", "Smith", "jane.smith@example.com", "Marketing", 65000.0, "555-0102");
        Employee employee3 = new Employee("Bob", "Johnson", "bob.johnson@example.com", "Engineering", 80000.0, "555-0103");
        Employee employee4 = new Employee("Alice", "Brown", "alice.brown@example.com", "HR", 60000.0, "555-0104");
        Employee employee5 = new Employee("Charlie", "Wilson", "charlie.wilson@example.com", "Sales", 70000.0, "555-0105");
        
        // Save employees to database
        employeeRepository.save(employee1);
        employeeRepository.save(employee2);
        employeeRepository.save(employee3);
        employeeRepository.save(employee4);
        employeeRepository.save(employee5);
        
        System.out.println("Sample data initialized successfully!");
    }
}
