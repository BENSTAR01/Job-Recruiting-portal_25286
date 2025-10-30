package com.example.Recruitment.repository;

import com.example.Recruitment.model.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {
    List<Candidate> findByFullNameContainingIgnoreCase(String fullName);
    List<Candidate> findByEmailContainingIgnoreCase(String email);
    List<Candidate> findBySkillsContainingIgnoreCase(String skills);
    // Exact email lookups used by CandidateService
    java.util.Optional<Candidate> findByEmail(String email);
    boolean existsByEmail(String email);
}
