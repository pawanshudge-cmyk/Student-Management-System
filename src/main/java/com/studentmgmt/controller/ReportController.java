package com.studentmgmt.controller;

import com.studentmgmt.entity.Marks;
import com.studentmgmt.entity.Student;
import com.studentmgmt.service.MarksService;
import com.studentmgmt.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/reports")
public class ReportController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private MarksService marksService;

    @GetMapping
    public String showReportPage(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "reports/index";
    }

    @GetMapping("/student/{studentId}")
    public String generateStudentReport(@PathVariable Long studentId, Model model) {
        Student student = studentService.getStudentById(studentId);
        List<Marks> marksList = marksService.getMarksByStudent(studentId);
        int totalMarks = marksService.calculateTotalMarks(studentId);
        double percentage = marksService.calculatePercentage(studentId);

        String overallGrade;
        if (percentage >= 90) overallGrade = "A+";
        else if (percentage >= 80) overallGrade = "A";
        else if (percentage >= 70) overallGrade = "B+";
        else if (percentage >= 60) overallGrade = "B";
        else if (percentage >= 50) overallGrade = "C";
        else if (percentage >= 40) overallGrade = "D";
        else overallGrade = "F";

        model.addAttribute("student", student);
        model.addAttribute("marksList", marksList);
        model.addAttribute("totalMarks", totalMarks);
        model.addAttribute("percentage", String.format("%.2f", percentage));
        model.addAttribute("overallGrade", overallGrade);
        model.addAttribute("totalSubjects", marksList.size());

        return "reports/student-report";
    }
}
