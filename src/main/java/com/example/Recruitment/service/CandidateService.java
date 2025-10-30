package com.example.Recruitment.service;

import com.example.Recruitment.model.Candidate;
import com.example.Recruitment.repository.CandidateRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;

    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    public Optional<Candidate> getCandidateById(Long id) {
        return candidateRepository.findById(id);
    }

    public Optional<Candidate> getCandidateByEmail(String email) {
        return candidateRepository.findByEmail(email);
    }

    public boolean existsByEmail(String email) {
        return candidateRepository.existsByEmail(email);
    }

    public Candidate createCandidate(Candidate candidate) {
        return candidateRepository.save(candidate);
    }

    public Candidate updateCandidate(Long id, Candidate updated) {
        return candidateRepository.findById(id)
                .map(c -> {
                    c.setName(updated.getName());
                    c.setEmail(updated.getEmail());
                    c.setPhone(updated.getPhone());
                    c.setSkills(updated.getSkills());
                    c.setResume(updated.getResume());
                    return candidateRepository.save(c);
                })
                .orElseThrow(() -> new RuntimeException("Candidate not found"));
    }

    public void deleteCandidate(Long id) {
        candidateRepository.deleteById(id);
    }
}
