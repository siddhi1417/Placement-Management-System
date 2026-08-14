package com.placement.placement_management_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.placement.placement_management_system.entity.Student;
import com.placement.placement_management_system.exception.ResourceNotFoundException;
import com.placement.placement_management_system.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Student not found with ID: " + id));
    }

    public Student createStudent(Student student) {

        if (studentRepository.findByEmail(student.getEmail()).isPresent()) {
            throw new RuntimeException(
                "Student with this email already exists");
        }

        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student updatedStudent) {

        Student existingStudent = getStudentById(id);

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setPhone(updatedStudent.getPhone());
        existingStudent.setBranch(updatedStudent.getBranch());
        existingStudent.setCgpa(updatedStudent.getCgpa());
        existingStudent.setGraduationYear(updatedStudent.getGraduationYear());
        existingStudent.setSkills(updatedStudent.getSkills());
        existingStudent.setResumeUrl(updatedStudent.getResumeUrl());

        return studentRepository.save(existingStudent);
    }

    public void deleteStudent(Long id) {

        Student student = getStudentById(id);

        studentRepository.delete(student);
    }

    public List<Student> searchByName(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Student> searchByBranch(String branch) {
        return studentRepository.findByBranchContainingIgnoreCase(branch);
    }
}