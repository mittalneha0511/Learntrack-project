package com.airtribe.learntrack.util;

//utility class for generating unique IDs for students, courses, and enrollments
public class IdGenerator {

    //use of static counters to generate unique IDs for each entity type
    private static int studentCounter = 1;
    private static int courseCounter = 1;
    private static int enrollmentCounter = 1;
    
    public static int getNextStudentId(){
        return studentCounter++;
    }
    
    public static int getNextCourseId() {
        return courseCounter++;
    }
    
    public static int getNextEnrollmentId() {
        return enrollmentCounter++;
    }
}
