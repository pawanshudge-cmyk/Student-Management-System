package com.studentmgmt.repository;

import com.studentmgmt.entity.Marks;
import com.studentmgmt.entity.Student;
import com.studentmgmt.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MarksRepository extends JpaRepository<Marks, Long> {
    List<Marks> findByStudent(Student student);
    List<Marks> findByStudentId(Long studentId);
    List<Marks> findBySubject(Subject subject);
    Optional<Marks> findByStudentAndSubject(Student student, Subject subject);
    List<Marks> findByStudentIdAndExamType(Long studentId, String examType);
}
