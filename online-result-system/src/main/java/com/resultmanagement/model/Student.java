package com.resultmanagement.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "student")
public class Student {
    @Id
    private String rollNo;
    private String name;
    private LocalDate dob;
    private String course;

    public Student() {}

    public Student(String rollNo, String name, LocalDate dob, String course) {
        this.rollNo = rollNo;
        this.name = name;
        this.dob = dob;
        this.course = course;
    }

    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
}
