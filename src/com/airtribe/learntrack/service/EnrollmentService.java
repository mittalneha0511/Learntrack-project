package com.airtribe.learntrack.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.exception.EntityNotFoundException;

public class EnrollmentService {
    private List<Enrollment> enrollments = new ArrayList<>();
    public void enrollStudent(Enrollment e) {
        enrollments.add(e);
        System.out.println("Enrollment successful for student " + e.getStudentId());
    }
    public List<Enrollment> getEnrollmentsByStudentId(int studentId) throws EntityNotFoundException {
        List<Enrollment> result = enrollments.stream()
                .filter(e -> e.getStudentId() == studentId) 
                .collect(Collectors.toList());
        if (result.isEmpty()) throw new EntityNotFoundException("No enrollments for this student.");
        return result;
    }
    //method to update enrollment status, demonstrating how to modify existing data and handle exceptions
    public void updateStatus(int enrollmentId, String newStatus) throws EntityNotFoundException {
        Enrollment e = enrollments.stream()
                .filter(en -> en.getStudentId() == enrollmentId)
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Enrollment not found."));
        e.setStatus(newStatus);
        System.out.println("Enrollment " + enrollmentId + " updated to " + newStatus);
    }
}
