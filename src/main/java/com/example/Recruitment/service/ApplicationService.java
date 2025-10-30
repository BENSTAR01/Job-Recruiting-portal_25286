package com.example.Recruitment.service;

import com.example.Recruitment.model.Application;
import com.example.Recruitment.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    // 🔹 Create or Update an Application
    public Application saveApplication(Application application) {
        return applicationRepository.save(application);
    }

    // 🔹 Get All Applications
    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    // 🔹 Get Application by ID
    public Optional<Application> getApplicationById(Long id) {
        return applicationRepository.findById(id);
    }

    // 🔹 Delete Application by ID
    public void deleteApplication(Long id) {
        applicationRepository.deleteById(id);
    }

    // 🔹 Get Applications by Candidate ID
    public List<Application> getApplicationsByCandidate(Long candidateId) {
        return applicationRepository.findByCandidateId(candidateId);
    }

    // 🔹 Get Applications by Employer ID
    public List<Application> getApplicationsByEmployer(Long employerId) {
        return applicationRepository.findByEmployerId(employerId);
    }
}
