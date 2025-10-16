package com.ey.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ey.dto.QuizResultDto;
import com.ey.dto.QuizResultResponse;
import com.ey.dto.QuizSubmissionDto;
import com.ey.dto.QuizSubmissionRequest;
import com.ey.entity.QuizQuestion;
import com.ey.entity.QuizResult;
import com.ey.repository.QuizQuestionRepository;
import com.ey.repository.QuizResultRepository;

import jakarta.transaction.Transactional;

@Service
public class QuizResultServiceImpl implements QuizResultService {

    @Autowired
    private QuizResultRepository quizResultRepository;

    @Autowired
    private QuizQuestionRepository quizQuestionRepository;

    @Override
    @Transactional
    public QuizResultResponse evaluateAndSaveResult(QuizSubmissionRequest request) {
        if (request == null || request.getSubmissions() == null || request.getSubmissions().isEmpty()) {
            throw new IllegalArgumentException("No submissions provided");
        }

        List<QuizResultDto> resultList = new ArrayList<>();
        int correctCount = 0;

        for (QuizSubmissionDto submission : request.getSubmissions()) {
            QuizQuestion question = quizQuestionRepository.findById(submission.getQuestionId())
                    .orElseThrow(() -> new RuntimeException("Question not found: " + submission.getQuestionId()));

            boolean isCorrect = java.util.Objects.equals(
                    question.getCorrectOption() == null ? null : question.getCorrectOption().trim(),
                    submission.getSelectedOption() == null ? null : submission.getSelectedOption().trim()
            );

            if (isCorrect) correctCount++;

            QuizResult resultEntity = new QuizResult(
                    request.getStudentId(),
                    request.getQuizId(),
                    question.getId(),
                    question.getQuestion(),
                    submission.getSelectedOption(),
                    isCorrect
            );
            quizResultRepository.save(resultEntity);

            QuizResultDto dto = new QuizResultDto(
                    question.getId(),
                    question.getQuestion(),
                    submission.getSelectedOption(),
                    isCorrect
            );
            resultList.add(dto);
        }

        QuizResultResponse response = new QuizResultResponse();
        response.setTotalQuestions(request.getSubmissions().size());
        response.setCorrectAnswer(correctCount);
        response.setResults(resultList);
        return response;
    }

    @Override
    public QuizResultResponse getResultForStudent(Long studentId, Long quizId) {
        List<QuizResult> results = quizResultRepository.findByStudentIdAndQuizId(studentId, quizId);
        List<QuizResultDto> dtoList = new ArrayList<>();
        int correctCount = 0;

        for (QuizResult r : results) {
            if (r.isCorrect()) correctCount++;
            QuizResultDto dto = new QuizResultDto();
            dto.setQuestionId(r.getQuestionId());
            dto.setQuestion(r.getQuestion());
            dto.setSelectedOption(r.getSelectedOption());
            dto.setCorrect(r.isCorrect());
            dtoList.add(dto);
        }

        QuizResultResponse response = new QuizResultResponse();
        response.setTotalQuestions(results.size());
        response.setCorrectAnswer(correctCount);
        response.setResults(dtoList);
        return response;
    }

    @Override
    public List<QuizResultResponse> getAllResultsForStudent(Long studentId) {
        List<Long> quizIds = quizResultRepository.findDistinctQuizIdsByStudentId(studentId);
        List<QuizResultResponse> responses = new ArrayList<>();
        for (Long quizId : quizIds) {
            responses.add(getResultForStudent(studentId, quizId));
        }
        return responses;
    }
    

}

