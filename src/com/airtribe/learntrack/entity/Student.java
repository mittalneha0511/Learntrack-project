package com.airtribe.learntrack.entity;

//inheriting from Person class to reuse common attributes like id, name, email
public class Student extends Person {

    //use of private access modifier to encapsulate attributes
    private String batch;
    private boolean active;

    //default constructor for flexibility in object creation
    public Student() {}

    //parameterized constructor
    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }
    
    // Overloaded constructor
    public Student(int id, String firstName, String lastName, String batch) {
        //calling superclass constructor to initialize common attributes
        super(id, firstName, lastName, "");
        this.batch = batch;
        this.active = true;
    }
    
    public String getBatch() {
        return batch;
    }
    
    public void setBatch(String batch) {
        this.batch = batch;
    }
    
    public boolean isActive() {
        return active;
    }
   
    public void setActive(boolean active) {
        this.active = active;
    }
    
    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (" + batch + ")";
    }
}
