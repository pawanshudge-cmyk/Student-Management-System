package com.studentmgmt.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "marks")
public class Marks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    @NotNull(message = "Marks obtained is required")
    @Min(value = 0, message = "Marks cannot be negative")
    @Max(value = 100, message = "Marks cannot exceed 100")
    @Column(name = "marks_obtained")
    private Integer marksObtained;

    private String grade;

    private String examType; // Internal, External, Practical

    public Marks() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }

    public Integer getMarksObtained() { return marksObtained; }
    public void setMarksObtained(Integer marksObtained) { this.marksObtained = marksObtained; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public String getExamType() { return examType; }
    public void setExamType(String examType) { this.examType = examType; }

    // Calculate grade based on marks
    public void calculateGrade() {
        if (marksObtained >= 90) this.grade = "A+";
        else if (marksObtained >= 80) this.grade = "A";
        else if (marksObtained >= 70) this.grade = "B+";
        else if (marksObtained >= 60) this.grade = "B";
        else if (marksObtained >= 50) this.grade = "C";
        else if (marksObtained >= 40) this.grade = "D";
        else this.grade = "F";
    }
}
