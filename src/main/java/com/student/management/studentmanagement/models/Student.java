package com.student.management.studentmanagement.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int studentId;

    @NotBlank(message = "Full name is required")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    private String studentFullName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String studentEmail;

    @NotNull(message = "Age is required")
    @Min(value = 15, message = "Age must be at least 15")
    @Max(value = 100, message = "Age must not exceed 100")
    private Integer studentAge;

    @NotBlank(message = "College name is required")
    private String studentCollageName;

    @NotBlank(message = "Course is required")
    private String studentCourse;

    @NotBlank(message = "Batch number is required")
    private String studentBatchNumber;

    @NotBlank(message = "Batch mode is required")
    private String studentBatchMode;

    @NotBlank(message = "Fees Paid status is required (Yes/No)")
    private String studentFeesPaid;

    // Getters and Setters

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentFullName() {
        return studentFullName;
    }

    public void setStudentFullName(String studentFullName) {
        this.studentFullName = studentFullName;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }

    public Integer getStudentAge() {
        return studentAge;
    }

    public void setStudentAge(Integer studentAge) {
        this.studentAge = studentAge;
    }

    public String getStudentCollageName() {
        return studentCollageName;
    }

    public void setStudentCollageName(String studentCollageName) {
        this.studentCollageName = studentCollageName;
    }

    public String getStudentCourse() {
        return studentCourse;
    }

    public void setStudentCourse(String studentCourse) {
        this.studentCourse = studentCourse;
    }

    public String getStudentBatchNumber() {
        return studentBatchNumber;
    }

    public void setStudentBatchNumber(String studentBatchNumber) {
        this.studentBatchNumber = studentBatchNumber;
    }

    public String getStudentBatchMode() {
        return studentBatchMode;
    }

    public void setStudentBatchMode(String studentBatchMode) {
        this.studentBatchMode = studentBatchMode;
    }

    public String getStudentFeesPaid() {
        return studentFeesPaid;
    }

    public void setStudentFeesPaid(String studentFeesPaid) {
        this.studentFeesPaid = studentFeesPaid;
    }
}
