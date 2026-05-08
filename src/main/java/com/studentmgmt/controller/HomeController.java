package com.studentmgmt.controller;

import com.studentmgmt.service.MarksService;
import com.studentmgmt.service.StudentService;
import com.studentmgmt.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private SubjectService subjectService;

    @Autowired
    private MarksService marksService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("totalStudents", studentService.getAllStudents().size());
        model.addAttribute("totalSubjects", subjectService.getAllSubjects().size());
        model.addAttribute("totalMarksRecords", marksService.getAllMarks().size());
        return "home";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
