package com.example.Recruitment.controller;

import com.example.Recruitment.model.Job;
import com.example.Recruitment.repository.JobRepository;
import com.example.Recruitment.repository.EmployerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "*")
public class JobController {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private EmployerRepository employerRepository;

    // ✅ Create job (linked to an employer)
    @PostMapping
    public Job createJob(@RequestBody Job job) {
        if (job.getEmployer() != null && job.getEmployer().getId() != null) {
            employerRepository.findById(job.getEmployer().getId())
                    .ifPresent(job::setEmployer);
        }
        return jobRepository.save(job);
    }

    // ✅ Get all jobs
    @GetMapping
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    // ✅ Get paginated jobs
    @GetMapping("/page")
    public Page<Job> getPaginatedJobs(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "5") int size) {
        return jobRepository.findAll(PageRequest.of(page, size));
    }

    // ✅ Get job by ID
    @GetMapping("/{id}")
    public Optional<Job> getJobById(@PathVariable Long id) {
        return jobRepository.findById(id);
    }

    // ✅ Update job
    @PutMapping("/{id}")
    public Job updateJob(@PathVariable Long id, @RequestBody Job updatedJob) {
        return jobRepository.findById(id).map(job -> {
            job.setTitle(updatedJob.getTitle());
            job.setDescription(updatedJob.getDescription());
            job.setCategory(updatedJob.getCategory());
            job.setSalaryRange(updatedJob.getSalaryRange());
            job.setLocation(updatedJob.getLocation());
            job.setType(updatedJob.getType());
            job.setDeadline(updatedJob.getDeadline());
            return jobRepository.save(job);
        }).orElseThrow(() -> new RuntimeException("Job not found with id " + id));
    }

    // ✅ Delete job
    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Long id) {
        jobRepository.deleteById(id);
        return "Job deleted successfully!";
    }

    // ✅ Search jobs by title, category, or location
    @GetMapping("/search")
    public List<Job> searchJobs(@RequestParam(required = false) String title,
                                @RequestParam(required = false) String category,
                                @RequestParam(required = false) String location) {
        List<Job> all = jobRepository.findAll();
        if (title != null) {
            return all.stream()
                    .filter(j -> j.getTitle() != null && j.getTitle().toLowerCase().contains(title.toLowerCase()))
                    .toList();
        } else if (category != null) {
            return all.stream()
                    .filter(j -> j.getCategory() != null && j.getCategory().toLowerCase().contains(category.toLowerCase()))
                    .toList();
        } else if (location != null) {
            return all.stream()
                    .filter(j -> j.getLocation() != null && j.getLocation().toLowerCase().contains(location.toLowerCase()))
                    .toList();
        }
        return all;
    }

    // ✅ Get all jobs posted by a specific employer
    @GetMapping("/employer/{employerId}")
    public List<Job> getJobsByEmployer(@PathVariable Long employerId) {
        return jobRepository.findByEmployerId(employerId);
    }
}
