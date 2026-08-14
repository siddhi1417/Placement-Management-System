package com.placement.placement_management_system.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.placement.placement_management_system.repository.ApplicationRepository;
import com.placement.placement_management_system.repository.CompanyRepository;
import com.placement.placement_management_system.repository.InterviewRepository;
import com.placement.placement_management_system.repository.JobRepository;
import com.placement.placement_management_system.repository.PlacementRepository;
import com.placement.placement_management_system.repository.StudentRepository;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final StudentRepository studentRepository;
    private final CompanyRepository companyRepository;
    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;
    private final PlacementRepository placementRepository;
    private final InterviewRepository interviewRepository;

    public DashboardController(
            StudentRepository studentRepository,
            CompanyRepository companyRepository,
            JobRepository jobRepository,
            ApplicationRepository applicationRepository,
            PlacementRepository placementRepository,
            InterviewRepository interviewRepository) {

        this.studentRepository = studentRepository;
        this.companyRepository = companyRepository;
        this.jobRepository = jobRepository;
        this.applicationRepository = applicationRepository;
        this.placementRepository = placementRepository;
        this.interviewRepository = interviewRepository;
    }

    @GetMapping
    public ResponseEntity<Map<String, Long>> getDashboard() {

        Map<String, Long> dashboard = new HashMap<>();

        dashboard.put("totalStudents", studentRepository.count());
        dashboard.put("totalCompanies", companyRepository.count());
        dashboard.put("totalJobs", jobRepository.count());
        dashboard.put("totalApplications", applicationRepository.count());
        dashboard.put("totalPlacements", placementRepository.count());
        dashboard.put("totalInterviews", interviewRepository.count());

        return ResponseEntity.ok(dashboard);
    }
}