package com.example.Recruitment.controller;

import com.example.Recruitment.model.Application;
import com.example.Recruitment.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*")
public class ApplicationController {

    @Autowired
    private ApplicationRepository applicationRepository;

    // ✅ Create application
    @PostMapping
    public Application createApplication(@RequestBody Application application) {
        return applicationRepository.save(application);
    }

    // ✅ Get all applications
    @GetMapping
    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    // ✅ Paginated applications
    @GetMapping("/page")
    public Page<Application> getPaginatedApplications(@RequestParam(defaultValue = "0") int page,
                                                      @RequestParam(defaultValue = "5") int size) {
        return applicationRepository.findAll(PageRequest.of(page, size));
    }

    // ✅ Get by ID
    @GetMapping("/{id}")
    public Optional<Application> getApplicationById(@PathVariable Long id) {
        return applicationRepository.findById(id);
    }

    // ✅ Update status
    @PutMapping("/{id}")
    public Application updateStatus(@PathVariable Long id, @RequestBody Application updatedApp) {
        return applicationRepository.findById(id).map(app -> {
            app.setStatus(updatedApp.getStatus());
            return applicationRepository.save(app);
        }).orElseThrow(() -> new RuntimeException("Application not found with id " + id));
    }

    // ✅ Delete application
    @DeleteMapping("/{id}")
    public String deleteApplication(@PathVariable Long id) {
        applicationRepository.deleteById(id);
        return "Application deleted successfully!";
    }

    // ✅ Custom findBy queries
    @GetMapping("/status/{status}")
    public List<Application> findByStatus(@PathVariable String status) {
        return applicationRepository.findByStatusIgnoreCase(status);
    }

    @GetMapping("/exists")
    public boolean existsByCandidateAndJob(@RequestParam Long candidateId, @RequestParam Long jobId) {
        return applicationRepository.existsByCandidate_IdAndJob_Id(candidateId, jobId);
    }
}
