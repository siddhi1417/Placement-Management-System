package com.placement.placement_management_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.placement.placement_management_system.entity.Application;
import com.placement.placement_management_system.exception.ResourceNotFoundException;
import com.placement.placement_management_system.repository.ApplicationRepository;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;

    public ApplicationService(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    public Application getApplicationById(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Application not found with ID: " + id));
    }

    public Application createApplication(Application application) {
        return applicationRepository.save(application);
    }

    public Application updateApplication(
            Long id, Application updatedApplication) {

        Application existingApplication = getApplicationById(id);

        existingApplication.setStudentId(
                updatedApplication.getStudentId());

        existingApplication.setJobId(
                updatedApplication.getJobId());

        existingApplication.setApplicationDate(
                updatedApplication.getApplicationDate());

        existingApplication.setStatus(
                updatedApplication.getStatus());

        return applicationRepository.save(existingApplication);
    }

    public void deleteApplication(Long id) {
        Application application = getApplicationById(id);
        applicationRepository.delete(application);
    }
}