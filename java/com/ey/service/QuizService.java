package com.ey.service;

import java.util.List;
import com.ey.dto.QuizDto;

public interface QuizService {

    QuizDto createQuiz(QuizDto quizDto);

    QuizDto getQuizById(Long id);

    List<QuizDto> getAllQuizzes();

    List<QuizDto> getQuizzesByTeacher(Long teacherId);

    QuizDto updateQuiz(Long id, QuizDto quizDto);

    void deleteQuiz(Long id);
}
