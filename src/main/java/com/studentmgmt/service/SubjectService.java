package com.studentmgmt.service;

import com.studentmgmt.entity.Subject;
import com.studentmgmt.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    public Subject getSubjectById(Long id) {
        return subjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subject not found with id: " + id));
    }

    public Subject saveSubject(Subject subject) {
        return subjectRepository.save(subject);
    }

    public Subject updateSubject(Long id, Subject subject) {
        Subject existing = getSubjectById(id);
        existing.setSubjectName(subject.getSubjectName());
        existing.setSubjectCode(subject.getSubjectCode());
        existing.setSemester(subject.getSemester());
        existing.setMaxMarks(subject.getMaxMarks());
        return subjectRepository.save(existing);
    }

    public void deleteSubject(Long id) {
        subjectRepository.deleteById(id);
    }

    public List<Subject> getSubjectsBySemester(String semester) {
        return subjectRepository.findBySemester(semester);
    }
}
