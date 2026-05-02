# LearnTrack

A console-based **Student & Course Management System** built using Core Java.

---

## Project Description

LearnTrack is a menu-driven application that allows administrators to manage students, courses, and enrollments. The system demonstrates fundamental Java concepts including OOP principles, collections, exception handling, and clean code practices.

### Features

**Student Management**
- Add new students
- View all students
- Search student by ID
- Deactivate students

**Course Management**
- Add new courses
- View all courses
- Activate/Deactivate courses

**Enrollment Management**
- Enroll students in courses
- View enrollments for a student
- Mark enrollments as completed/cancelled

---

## Technologies Used

- **Language:** Java 8 (JDK 1.8.0_322)
- **Data Storage:** In-memory using ArrayList
- **IDE:** VS Code / IntelliJ IDEA

---

## Project Structure

com.airtribe.learntrack
├── entity/                 # Data classes (Student, Course, Enrollment, Person)
├── service/                # Business logic (StudentService, CourseService, EnrollmentService)
├── ui/                     # Console interface (Main.java)
├── exception/              # Custom exceptions (EntityNotFoundException, InvalidInputException)
├── util/                   # Helper classes (IdGenerator, InputValidator)
└── docs/                   # Documentation files


---

## How to Compile and Run

### Prerequisites
- JDK 8 or higher installed
- Terminal or Command Prompt access

### Steps

1. **Clone or download the project**

2. **Navigate to the project directory**
   ```bash
   cd learntrack

3. Compile all Java files
    javac -d out src/com/airtribe/learntrack/**/*.java

4. Run the application
    java -cp out com.airtribe.learntrack.ui.Main

## Key Concepts Demonstrated
1. Encapsulation — Private fields with public getters/setters
2. Inheritance — Student and Trainer extend Person base class
3. Polymorphism — Method overriding (e.g., getDisplayName())
4. Static Members — ID counters in IdGenerator utility class
5. Constructor Overloading — Multiple constructors in entity classes
6. Collections — ArrayList for dynamic data storage
7. Exception Handling — Custom exceptions with try-catch blocks

## class diagram to represnt relationship between classes
![class diagram](<../images/class diagram.png>)