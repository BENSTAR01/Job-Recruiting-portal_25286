package com.example.Recruitment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Recruitment.model.Job;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByTitleContainingIgnoreCase(String title);
    List<Job> findByCategoryContainingIgnoreCase(String category);
    // Search by location string (stored on Job.location)
    List<Job> findByLocationContainingIgnoreCase(String location);
    List<Job> findByEmployerId(Long employerId);
}
