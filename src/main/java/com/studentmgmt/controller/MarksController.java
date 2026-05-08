package com.studentmgmt.controller;

import com.studentmgmt.entity.Marks;
import com.studentmgmt.service.MarksService;
import com.studentmgmt.service.StudentService;
import com.studentmgmt.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/marks")
public class MarksController {

    @Autowired
    private MarksService marksService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private SubjectService subjectService;

    @GetMapping
    public String listMarks(Model model) {
        model.addAttribute("marksList", marksService.getAllMarks());
        return "marks/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("subjects", subjectService.getAllSubjects());
        return "marks/add";
    }

    @PostMapping("/add")
    public String addMarks(@RequestParam Long studentId,
                           @RequestParam Long subjectId,
                           @RequestParam Integer marksObtained,
                           @RequestParam String examType) {
        marksService.saveMarks(studentId, subjectId, marksObtained, examType);
        return "redirect:/marks";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("marks", marksService.getMarksById(id));
        return "marks/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateMarks(@PathVariable Long id,
                              @RequestParam Integer marksObtained,
                              @RequestParam String examType) {
        marksService.updateMarks(id, marksObtained, examType);
        return "redirect:/marks";
    }

    @GetMapping("/delete/{id}")
    public String deleteMarks(@PathVariable Long id) {
        marksService.deleteMarks(id);
        return "redirect:/marks";
    }

    @GetMapping("/student/{studentId}")
    public String viewStudentMarks(@PathVariable Long studentId, Model model) {
        model.addAttribute("student", studentService.getStudentById(studentId));
        model.addAttribute("marksList", marksService.getMarksByStudent(studentId));
        model.addAttribute("totalMarks", marksService.calculateTotalMarks(studentId));
        model.addAttribute("percentage", String.format("%.2f", marksService.calculatePercentage(studentId)));
        return "marks/student-report";
    }
}
