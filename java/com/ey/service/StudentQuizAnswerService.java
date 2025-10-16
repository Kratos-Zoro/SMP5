package com.ey.service;

import java.util.List;
import com.ey.dto.StudentQuizAnswerDto;

public interface StudentQuizAnswerService {
    StudentQuizAnswerDto submitAnswer(StudentQuizAnswerDto dto);
    List<StudentQuizAnswerDto> getAnswersByStudent(Long studentId);
    List<StudentQuizAnswerDto> getAnswersByQuestion(Long questionId);
}
