package com.example.employeecrudapp.controller;

import com.example.employeecrudapp.model.FamilyMember;
import com.example.employeecrudapp.service.FamilyMemberService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees/{employeeId}/family-members")
@CrossOrigin(origins = "*")
public class FamilyMemberController {

    @Autowired
    private FamilyMemberService familyMemberService;

    // Add a family member to an employee
    @PostMapping
    public ResponseEntity<FamilyMember> addFamilyMember(
            @PathVariable Long employeeId,
            @Valid @RequestBody FamilyMember familyMember) {
        try {
            FamilyMember created = familyMemberService.addFamilyMember(employeeId, familyMember);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Get all family members for an employee
    @GetMapping
    public ResponseEntity<List<FamilyMember>> getFamilyMembers(@PathVariable Long employeeId) {
        try {
            List<FamilyMember> familyMembers = familyMemberService.getFamilyMembersByEmployeeId(employeeId);
            return ResponseEntity.ok(familyMembers);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete a family member
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFamilyMember(
            @PathVariable Long employeeId,
            @PathVariable Long id) {
        try {
            familyMemberService.deleteFamilyMember(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
