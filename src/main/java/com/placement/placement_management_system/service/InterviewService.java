package com.placement.placement_management_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.placement.placement_management_system.entity.Interview;
import com.placement.placement_management_system.exception.ResourceNotFoundException;
import com.placement.placement_management_system.repository.InterviewRepository;

@Service
public class InterviewService {

    private final InterviewRepository interviewRepository;

    public InterviewService(InterviewRepository interviewRepository) {
        this.interviewRepository = interviewRepository;
    }

    public List<Interview> getAllInterviews() {
        return interviewRepository.findAll();
    }

    public Interview getInterviewById(Long id) {
        return interviewRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Interview not found with ID: " + id));
    }

    public Interview createInterview(Interview interview) {
        return interviewRepository.save(interview);
    }

    public Interview updateInterview(
            Long id, Interview updatedInterview) {

        Interview existingInterview = getInterviewById(id);

        existingInterview.setApplicationId(
                updatedInterview.getApplicationId());

        existingInterview.setInterviewDate(
                updatedInterview.getInterviewDate());

        existingInterview.setInterviewTime(
                updatedInterview.getInterviewTime());

        existingInterview.setRound(
                updatedInterview.getRound());

        existingInterview.setMode(
                updatedInterview.getMode());

        existingInterview.setResult(
                updatedInterview.getResult());

        existingInterview.setFeedback(
                updatedInterview.getFeedback());

        return interviewRepository.save(existingInterview);
    }

    public void deleteInterview(Long id) {
        Interview interview = getInterviewById(id);
        interviewRepository.delete(interview);
    }
}