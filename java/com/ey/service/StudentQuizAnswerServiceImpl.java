package com.ey.service;

import com.ey.dto.StudentQuizAnswerDto;
import com.ey.entity.QuizQuestion;
import com.ey.entity.StudentQuizAnswer;
import com.ey.entity.User;
import com.ey.repository.QuizQuestionRepository;
import com.ey.repository.StudentQuizAnswerRepository;
import com.ey.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentQuizAnswerServiceImpl implements StudentQuizAnswerService {

    @Autowired
    private StudentQuizAnswerRepository answerRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private QuizQuestionRepository quizRepo;

    private StudentQuizAnswerDto toDto(StudentQuizAnswer entity) {
        return new StudentQuizAnswerDto(
                entity.getId(),
                entity.getQuestion() != null ? entity.getQuestion().getId() : null,
                entity.getStudent() != null ? entity.getStudent().getId() : null,
                entity.getSelectedOption()
        );
    }

    private StudentQuizAnswer toEntity(StudentQuizAnswerDto dto) {
        StudentQuizAnswer ans = new StudentQuizAnswer();
        ans.setId(dto.getId());
        ans.setSelectedOption(dto.getSelectedOption());

        if (dto.getStudentId() != null) {
            User student = userRepo.findById(dto.getStudentId())
                    .orElseThrow(() -> new RuntimeException("Student not found"));
            ans.setStudent(student);
        }

        if (dto.getQuestionId() != null) {
            QuizQuestion q = quizRepo.findById(dto.getQuestionId())
                    .orElseThrow(() -> new RuntimeException("Question not found"));
            ans.setQuestion(q);
        }

        return ans;
    }

    @Override
    public StudentQuizAnswerDto submitAnswer(StudentQuizAnswerDto dto) {
        return toDto(answerRepo.save(toEntity(dto)));
    }

    @Override
    public List<StudentQuizAnswerDto> getAnswersByStudent(Long studentId) {
        return answerRepo.findByStudentId(studentId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<StudentQuizAnswerDto> getAnswersByQuestion(Long questionId) {
        return answerRepo.findByQuestionId(questionId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}
