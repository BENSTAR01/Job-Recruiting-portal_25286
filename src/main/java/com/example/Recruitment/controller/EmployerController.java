package com.example.Recruitment.controller;

import com.example.Recruitment.model.Employer;
import com.example.Recruitment.repository.EmployerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employers")
@CrossOrigin(origins = "*")
public class EmployerController {

    @Autowired
    private EmployerRepository employerRepository;

    // ✅ Create employer
    @PostMapping
    public ResponseEntity<Employer> createEmployer(@RequestBody Employer employer) {
        Employer saved = employerRepository.save(employer);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();
        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(location);
        return new ResponseEntity<>(saved, headers, HttpStatus.CREATED);
    }

    // ✅ Get all employers
    @GetMapping
    public List<Employer> getAllEmployers() {
        return employerRepository.findAll();
    }

    // ✅ Get paginated employers
    @GetMapping("/page")
    public Page<Employer> getPaginatedEmployers(@RequestParam(defaultValue = "0") int page,
                                                @RequestParam(defaultValue = "5") int size) {
        return employerRepository.findAll(PageRequest.of(page, size));
    }

    // ✅ Get employer by ID
    @GetMapping("/{id}")
    public ResponseEntity<Employer> getEmployerById(@PathVariable Long id) {
        return employerRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ✅ Update employer
    @PutMapping("/{id}")
    public ResponseEntity<Employer> updateEmployer(@PathVariable Long id, @RequestBody Employer updatedEmployer) {
        return employerRepository.findById(id).map(employer -> {
            employer.setCompanyName(updatedEmployer.getCompanyName());
            employer.setContactPerson(updatedEmployer.getContactPerson());
            employer.setEmail(updatedEmployer.getEmail());
            employer.setPhone(updatedEmployer.getPhone());
            employer.setAddress(updatedEmployer.getAddress());
            Employer saved = employerRepository.save(employer);
            return ResponseEntity.ok(saved);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ✅ Delete employer
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployer(@PathVariable Long id) {
        if (!employerRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        employerRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ✅ Search employers by company name, contact person, or email
    @GetMapping("/search")
    public List<Employer> searchEmployers(@RequestParam(required = false) String company,
                                          @RequestParam(required = false) String contact,
                                          @RequestParam(required = false) String email) {
        List<Employer> all = employerRepository.findAll();
        if (company != null) {
            return all.stream()
                    .filter(e -> e.getCompanyName() != null && e.getCompanyName().toLowerCase().contains(company.toLowerCase()))
                    .toList();
        } else if (contact != null) {
            return all.stream()
                    .filter(e -> e.getContactPerson() != null && e.getContactPerson().toLowerCase().contains(contact.toLowerCase()))
                    .toList();
        } else if (email != null) {
            return all.stream()
                    .filter(e -> e.getEmail() != null && e.getEmail().toLowerCase().contains(email.toLowerCase()))
                    .toList();
        }
        return all;
    }
}
