package com.airtribe.learntrack.ui;

import java.util.Scanner;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;

public class Main {
    
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService();
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("===== LearnTrack Menu =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Deactivate Student");
            System.out.println("4. Add Course");
            System.out.println("5. View Courses");
            System.out.println("6. Toggle Course Active");
            System.out.println("7. Enroll Student");
            System.out.println("8. View Enrollments for Student");
            System.out.println("9. Exit");
  
            System.out.print("Choose option: ");
            int option;
            try {
                option = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input! Enter a number.");
                continue;
            }
            try {
                switch (option) {
                    case 1 : addStudent(sc);break;
                    case 2 : studentService.listAllStudents();break;
                    case 3 : deactivateStudent(sc);break;
                    case 4 : addCourse(sc);break;
                    case 5 : courseService.listAllCourses();break;
                    case 6 : toggleCourse(sc);break;
                    case 7 : enrollStudent(sc);break;
                    case 8 : viewEnrollments(sc);break;
                    case 9 : System.out.println("Goodbye!"); return;
                    default : System.out.println("Invalid choice!");
                }
            } catch (EntityNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
    private static void addStudent(Scanner sc) {
        int id = IdGenerator.getNextStudentId();
        System.out.print("First name: "); String first = sc.nextLine();
        System.out.print("Last name: "); String last = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Batch: "); String batch = sc.nextLine();
        studentService.addStudent(new Student(id, first, last, email, batch));
    }
    private static void deactivateStudent(Scanner sc) throws EntityNotFoundException {
        System.out.print("Enter student ID: ");
        int id = Integer.parseInt(sc.nextLine());
        studentService.deactivateStudent(id);
    }
    private static void addCourse(Scanner sc) {
        int id = IdGenerator.getNextCourseId();
        System.out.print("Course name: "); String name = sc.nextLine();
        System.out.print("Description: "); String desc = sc.nextLine();
        System.out.print("Duration (weeks): "); int weeks = Integer.parseInt(sc.nextLine());
        courseService.addCourse(new Course(id, name, desc, weeks));
    }
    private static void toggleCourse(Scanner sc) throws EntityNotFoundException {
        System.out.print("Enter course ID: ");
        int id = Integer.parseInt(sc.nextLine());
        courseService.toggleCourseActive(id);
    }
    private static void enrollStudent(Scanner sc) throws EntityNotFoundException {
        System.out.print("Student ID: ");
        int sid = Integer.parseInt(sc.nextLine());
        studentService.findStudentById(sid);
        System.out.print("Course ID: ");
        int cid = Integer.parseInt(sc.nextLine());
        courseService.findCourseById(cid);
        int eid = IdGenerator.getNextEnrollmentId();
        enrollmentService.enrollStudent(new Enrollment(eid, sid, cid, "ACTIVE"));
    }
    private static void viewEnrollments(Scanner sc) throws EntityNotFoundException {
        System.out.print("Student ID: ");
        int sid = Integer.parseInt(sc.nextLine());
        enrollmentService.getEnrollmentsByStudentId(sid).forEach(System.out::println);
    }
}
