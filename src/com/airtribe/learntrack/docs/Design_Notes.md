## Why ArrayList Instead of Array
Arrays have a fixed size—once created, you cannot add or remove elements. In a student management system, the number of students, courses, and enrollments changes constantly as users add or remove records.

ArrayList solves this by providing:
- Dynamic sizing — Grows and shrinks automatically
- Built-in methods — add(), remove(), get(), size() make operations simple
- No manual index management — No need to track the "next available slot"

## Where Static Members Are Used and Why
Static members belong to the class itself, not to individual objects. They're used when data or behavior should be shared across all instances.
    Why static in this project?
        - ID counters must be shared across all operations.
        - Every new student needs a unique ID regardless of which part of code creates it
        - No need to create an IdGenerator object—just call IdGenerator.getNextStudentId()

## Where Inheritance Is Used and What Was Gained
1. Code Reuse- Common fields (id, firstName, lastName, email) and methods written once in Person, reused by all child classes
2. Reduced Duplication- Without inheritance, Student and Trainer would each repeat the same 4 fields and their getters/setters
3. Consistency- All person-type entities share the same base structure
4. Polymorphism- Can override getDisplayName() for specialized behavior while keeping a common interface
5. Easier Maintenance- Change the base class once, all children inherit the update
6. Extensibility- Adding a new person type (e.g., Admin) is simple—just extend Person