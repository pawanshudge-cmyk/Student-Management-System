package com.studentmgmt.service;

import com.studentmgmt.entity.Marks;
import com.studentmgmt.entity.Student;
import com.studentmgmt.entity.Subject;
import com.studentmgmt.repository.MarksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarksService {

    @Autowired
    private MarksRepository marksRepository;

    @Autowired
    private StudentService studentService;

    @Autowired
    private SubjectService subjectService;

    public List<Marks> getAllMarks() {
        return marksRepository.findAll();
    }

    public Marks getMarksById(Long id) {
        return marksRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marks record not found with id: " + id));
    }

    public Marks saveMarks(Long studentId, Long subjectId, Integer marksObtained, String examType) {
        Student student = studentService.getStudentById(studentId);
        Subject subject = subjectService.getSubjectById(subjectId);

        Marks marks = new Marks();
        marks.setStudent(student);
        marks.setSubject(subject);
        marks.setMarksObtained(marksObtained);
        marks.setExamType(examType);
        marks.calculateGrade();

        return marksRepository.save(marks);
    }

    public Marks updateMarks(Long id, Integer marksObtained, String examType) {
        Marks existing = getMarksById(id);
        existing.setMarksObtained(marksObtained);
        existing.setExamType(examType);
        existing.calculateGrade();
        return marksRepository.save(existing);
    }

    public void deleteMarks(Long id) {
        marksRepository.deleteById(id);
    }

    public List<Marks> getMarksByStudent(Long studentId) {
        return marksRepository.findByStudentId(studentId);
    }

    public List<Marks> getMarksByStudentAndExamType(Long studentId, String examType) {
        return marksRepository.findByStudentIdAndExamType(studentId, examType);
    }

    // Report: Calculate total and percentage for a student
    public double calculatePercentage(Long studentId) {
        List<Marks> marksList = marksRepository.findByStudentId(studentId);
        if (marksList.isEmpty()) return 0;

        int totalMarks = marksList.stream().mapToInt(Marks::getMarksObtained).sum();
        int maxTotal = marksList.size() * 100;
        return (double) totalMarks / maxTotal * 100;
    }

    public int calculateTotalMarks(Long studentId) {
        List<Marks> marksList = marksRepository.findByStudentId(studentId);
        return marksList.stream().mapToInt(Marks::getMarksObtained).sum();
    }
}
