package com.example.Recruitment.repository;

import com.example.Recruitment.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByStatusIgnoreCase(String status);
    boolean existsByCandidate_IdAndJob_Id(Long candidateId, Long jobId);
    // Finder methods used by ApplicationService
    List<Application> findByCandidateId(Long candidateId);
    List<Application> findByEmployerId(Long employerId);
}
