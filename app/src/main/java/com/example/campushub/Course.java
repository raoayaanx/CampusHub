package com.example.campushub;

public class Course {
    private int id;
    private String title;
    private String instructor;
    private int credits;

    public Course(int id, String title, String instructor, int credits) {
        this.id = id;
        this.title = title;
        this.instructor = instructor;
        this.credits = credits;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getInstructor() { return instructor; }
    public int getCredits() { return credits; }

    public void setTitle(String title) { this.title = title; }
    public void setInstructor(String instructor) { this.instructor = instructor; }
    public void setCredits(int credits) { this.credits = credits; }
}
