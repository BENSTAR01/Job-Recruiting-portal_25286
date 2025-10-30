package com.example.Recruitment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Recruitment.model.Employer;

public interface EmployerRepository extends JpaRepository<Employer, Long> {
    List<Employer> findByCompanyNameContainingIgnoreCase(String companyName);
    List<Employer> findByContactPersonContainingIgnoreCase(String contactPerson);
    List<Employer> findByEmailContainingIgnoreCase(String email);
    // Exact email lookups used by service layer
    java.util.Optional<Employer> findByEmail(String email);
    boolean existsByEmail(String email);
}
