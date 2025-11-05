package com.example.demo.repository;

import com.example.demo.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByCompanyNameContainingIgnoreCaseOrJobTitleContainingIgnoreCaseOrSalaryContainingIgnoreCaseOrRequirementsContainingIgnoreCase(
            String companyName, String jobTitle, String salary, String requirements);
}