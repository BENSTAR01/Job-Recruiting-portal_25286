package com.example.Recruitment.controller;

import com.example.Recruitment.model.Candidate;
import com.example.Recruitment.repository.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/candidates")
@CrossOrigin(origins = "*")
public class CandidateController {

    @Autowired
    private CandidateRepository candidateRepository;

    // ✅ Create candidate
    @PostMapping
    public Candidate createCandidate(@RequestBody Candidate candidate) {
        return candidateRepository.save(candidate);
    }

    // ✅ Get all candidates
    @GetMapping
    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    // ✅ Get paginated candidates
    @GetMapping("/page")
    public Page<Candidate> getPaginatedCandidates(@RequestParam(defaultValue = "0") int page,
                                                  @RequestParam(defaultValue = "5") int size) {
        return candidateRepository.findAll(PageRequest.of(page, size));
    }

    // ✅ Get candidate by ID
    @GetMapping("/{id}")
    public Optional<Candidate> getCandidateById(@PathVariable Long id) {
        return candidateRepository.findById(id);
    }

    // ✅ Update candidate
    @PutMapping("/{id}")
    public Candidate updateCandidate(@PathVariable Long id, @RequestBody Candidate updatedCandidate) {
        return candidateRepository.findById(id).map(candidate -> {
            candidate.setFullName(updatedCandidate.getFullName());
            candidate.setEmail(updatedCandidate.getEmail());
            candidate.setPhone(updatedCandidate.getPhone());
            candidate.setResumeLink(updatedCandidate.getResumeLink());
            candidate.setSkills(updatedCandidate.getSkills());
            return candidateRepository.save(candidate);
        }).orElseThrow(() -> new RuntimeException("Candidate not found with id " + id));
    }

    // ✅ Delete candidate
    @DeleteMapping("/{id}")
    public String deleteCandidate(@PathVariable Long id) {
        candidateRepository.deleteById(id);
        return "Candidate deleted successfully!";
    }

    // ✅ Search candidates by name, email, or skills
    @GetMapping("/search")
    public List<Candidate> searchCandidates(@RequestParam(required = false) String name,
                                            @RequestParam(required = false) String email,
                                            @RequestParam(required = false) String skill) {
        List<Candidate> all = candidateRepository.findAll();
        if (name != null) {
            return all.stream()
                    .filter(c -> c.getFullName() != null && c.getFullName().toLowerCase().contains(name.toLowerCase()))
                    .toList();
        } else if (email != null) {
            return all.stream()
                    .filter(c -> c.getEmail() != null && c.getEmail().toLowerCase().contains(email.toLowerCase()))
                    .toList();
        } else if (skill != null) {
            return all.stream()
                    .filter(c -> c.getSkills() != null && c.getSkills().toLowerCase().contains(skill.toLowerCase()))
                    .toList();
        }
        return all;
    }
}
