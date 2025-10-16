package com.ey.service;

import com.ey.dto.QuizQuestionDto;
import java.util.List;

public interface QuizQuestionService {

    QuizQuestionDto createQuestion(QuizQuestionDto dto);
    QuizQuestionDto updateQuestion(Long id, QuizQuestionDto dto);
    List<QuizQuestionDto> getAllQuestions();
    QuizQuestionDto getQuestionById(Long id);
    List<QuizQuestionDto> getQuestionsByTeacher(Long teacherId);
    List<QuizQuestionDto> getQuestionsByQuiz(Long quizId);
    void deleteQuestion(Long id);
}
