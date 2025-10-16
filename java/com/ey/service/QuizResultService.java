package com.ey.service;

import java.util.List;

import com.ey.dto.QuizResultResponse;
import com.ey.dto.QuizSubmissionRequest;

public interface QuizResultService {
    QuizResultResponse evaluateAndSaveResult(QuizSubmissionRequest request);
    QuizResultResponse getResultForStudent(Long studentId, Long quizId);
    List<QuizResultResponse> getAllResultsForStudent(Long studentId);
}
