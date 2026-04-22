package com.example.employeecrudapp.repository;

import com.example.employeecrudapp.model.FamilyMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FamilyMemberRepository extends JpaRepository<FamilyMember, Long> {

    List<FamilyMember> findByEmployeeId(Long employeeId);

    void deleteByEmployeeId(Long employeeId);
}
