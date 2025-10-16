package com.ey.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ey.entity.StudentQuizAnswer;

@Repository
public interface StudentQuizAnswerRepository extends JpaRepository<StudentQuizAnswer, Long> {
    List<StudentQuizAnswer> findByStudentId(Long studentId);
    List<StudentQuizAnswer> findByQuestionId(Long questionId);
}