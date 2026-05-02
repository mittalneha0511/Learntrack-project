package com.airtribe.learntrack.service;

import java.util.ArrayList;
import java.util.List;
//service class for managing courses, including adding, finding, toggling active status, and listing courses
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;

public class CourseService {
    private List<Course> courses = new ArrayList<>();
    public void addCourse(Course c) {
        courses.add(c);
        System.out.println("Course added: " + c.getCourseName());
    }
    public Course findCourseById(int id) throws EntityNotFoundException {
        return courses.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Course not found."));
    }
    public void toggleCourseActive(int id) throws EntityNotFoundException {
        Course c = findCourseById(id);
        c.setActive(!c.isActive());
        System.out.println("Course '" + c.getCourseName() + "' active=" + c.isActive());
    }
    public void listAllCourses() {
        if (courses.isEmpty()) System.out.println("No courses yet.");
        else courses.forEach(System.out::println);
    }
    public List<Course> getAllCourses() {
        return courses;
    }
}
