package com.studentmgmt.controller;

import com.studentmgmt.entity.Subject;
import com.studentmgmt.service.SubjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/subjects")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @GetMapping
    public String listSubjects(Model model) {
        model.addAttribute("subjects", subjectService.getAllSubjects());
        return "subjects/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("subject", new Subject());
        return "subjects/add";
    }

    @PostMapping("/add")
    public String addSubject(@Valid @ModelAttribute("subject") Subject subject,
                             BindingResult result) {
        if (result.hasErrors()) {
            return "subjects/add";
        }
        subjectService.saveSubject(subject);
        return "redirect:/subjects";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("subject", subjectService.getSubjectById(id));
        return "subjects/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateSubject(@PathVariable Long id,
                                @Valid @ModelAttribute("subject") Subject subject,
                                BindingResult result) {
        if (result.hasErrors()) {
            return "subjects/edit";
        }
        subjectService.updateSubject(id, subject);
        return "redirect:/subjects";
    }

    @GetMapping("/delete/{id}")
    public String deleteSubject(@PathVariable Long id) {
        subjectService.deleteSubject(id);
        return "redirect:/subjects";
    }
}
