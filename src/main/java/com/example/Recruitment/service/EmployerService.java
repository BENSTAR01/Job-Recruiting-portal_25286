package com.example.Recruitment.service;

import com.example.Recruitment.model.Employer;
import com.example.Recruitment.repository.EmployerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployerService {

    private final EmployerRepository employerRepository;

    public EmployerService(EmployerRepository employerRepository) {
        this.employerRepository = employerRepository;
    }

    public List<Employer> getAllEmployers() {
        return employerRepository.findAll();
    }

    public Optional<Employer> getEmployerById(Long id) {
        return employerRepository.findById(id);
    }

    public Optional<Employer> getEmployerByEmail(String email) {
        return employerRepository.findByEmail(email);
    }

    public boolean existsByEmail(String email) {
        return employerRepository.existsByEmail(email);
    }

    public Employer createEmployer(Employer employer) {
        return employerRepository.save(employer);
    }

    public Employer updateEmployer(Long id, Employer updated) {
        return employerRepository.findById(id)
                .map(e -> {
                    e.setName(updated.getName());
                    e.setEmail(updated.getEmail());
                    e.setCompanyName(updated.getCompanyName());
                    e.setPhone(updated.getPhone());
                    return employerRepository.save(e);
                })
                .orElseThrow(() -> new RuntimeException("Employer not found"));
    }

    public void deleteEmployer(Long id) {
        employerRepository.deleteById(id);
    }
}
