package com.example.employeecrudapp.service;

import com.example.employeecrudapp.model.Employee;
import com.example.employeecrudapp.model.FamilyMember;
import com.example.employeecrudapp.repository.EmployeeRepository;
import com.example.employeecrudapp.repository.FamilyMemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FamilyMemberService {

    @Autowired
    private FamilyMemberRepository familyMemberRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    // Add a family member to an employee
    public FamilyMember addFamilyMember(Long employeeId, FamilyMember familyMember) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found with id " + employeeId));
        familyMember.setEmployee(employee);
        return familyMemberRepository.save(familyMember);
    }

    // Get all family members for an employee
    public List<FamilyMember> getFamilyMembersByEmployeeId(Long employeeId) {
        if (!employeeRepository.existsById(employeeId)) {
            throw new RuntimeException("Employee not found with id " + employeeId);
        }
        return familyMemberRepository.findByEmployeeId(employeeId);
    }

    // Delete a family member by ID
    public void deleteFamilyMember(Long id) {
        Optional<FamilyMember> optionalFamilyMember = familyMemberRepository.findById(id);
        if (optionalFamilyMember.isPresent()) {
            familyMemberRepository.deleteById(id);
        } else {
            throw new RuntimeException("Family member not found with id " + id);
        }
    }
}
