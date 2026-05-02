package com.airtribe.learntrack.entity;

import java.time.LocalDate;

public class Enrollment {
    private int id;
    private int studentId;
    private int courseId;
    private LocalDate enrollmentDate;
    private String status;
   
    public Enrollment(int id, int studentId, int courseId, String status) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = LocalDate.now();
        this.status = status;
    }
    
    public int getStudentId() {
        return studentId;
    }
    
    public int getCourseId() {
        return courseId;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return id + ": Student " + studentId + " → Course " + courseId + " [" + status + "]";
    }
}
