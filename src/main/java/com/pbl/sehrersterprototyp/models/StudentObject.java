package com.pbl.sehrersterprototyp.models;

import jakarta.persistence.*;

@Entity
@Table(name = "studentobjects")
public class StudentObject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long studentId;

    @Column(unique = true)
    private String name;

    @Column(nullable = false)
    private double marks;

    @Column(nullable = false,unique = true)
    private String email;

    @Column(nullable = false)
    private double attendance;

    @Column(nullable = false)
    private String year;

    @Column(nullable = false)
    private String branch;

    @Column(nullable = false)
    private String rollNo;

    @Column(nullable = false)
    private double subjectAttendance1;

    @Column(nullable = false)
    private double subjectAttendance2;

    @Column(nullable = false)
    private double subjectAttendance3;

    @Column(nullable = false)
    private double subjectMarks1;

    @Column(nullable = false)
    private double subjectMarks2;

    @Column(nullable = false)
    private double subjectMarks3;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSubjectAttendance1() {
        return subjectAttendance1;
    }

    public void setSubjectAttendance1(double subjectAttendance1) {
        this.subjectAttendance1 = subjectAttendance1;
    }

    public double getSubjectAttendance2() {
        return subjectAttendance2;
    }

    public void setSubjectAttendance2(double subjectAttendance2) {
        this.subjectAttendance2 = subjectAttendance2;
    }

    public double getSubjectAttendance3() {
        return subjectAttendance3;
    }

    public void setSubjectAttendance3(double subjectAttendance3) {
        this.subjectAttendance3 = subjectAttendance3;
    }

    public double getSubjectMarks1() {
        return subjectMarks1;
    }

    public void setSubjectMarks1(double subjectMarks1) {
        this.subjectMarks1 = subjectMarks1;
    }

    public double getSubjectMarks2() {
        return subjectMarks2;
    }

    public void setSubjectMarks2(double subjectMarks2) {
        this.subjectMarks2 = subjectMarks2;
    }

    public double getSubjectMarks3() {
        return subjectMarks3;
    }

    public void setSubjectMarks3(double subjectMarks3) {
        this.subjectMarks3 = subjectMarks3;
    }

    public long getStudentId() {
        return studentId;
    }

    public void setStudentId(long studentId) {
        this.studentId = studentId;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public long getId() {
        return studentId;
    }

    public void setId(long studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public double getAttendance() {
        return attendance;
    }

    public void setAttendance(double attendance) {
        this.attendance = attendance;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

}