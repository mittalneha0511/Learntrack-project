package com.airtribe.learntrack.service;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;

public class StudentService {
    private List<Student> students = new ArrayList<>();
    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added: " + s.getDisplayName());
    }
    public Student findStudentById(int id) throws EntityNotFoundException {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Student not found."));
    }
    public void deactivateStudent(int id) throws EntityNotFoundException {
        Student s = findStudentById(id);
        s.setActive(false);
        System.out.println("Student deactivated: " + s.getDisplayName());
    }
    public void listAllStudents() {
        if (students.isEmpty()) System.out.println("No students yet.");
        else students.forEach(s -> System.out.println(s.getId() + " - " + s.getDisplayName() + " (Active: " + s.isActive() + ")"));
    }
    public List<Student> getAllStudents() {
        return students;
    }
}
