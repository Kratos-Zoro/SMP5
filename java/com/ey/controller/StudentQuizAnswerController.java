package com.ey.controller;

import com.ey.dto.StudentQuizAnswerDto;
import com.ey.service.StudentQuizAnswerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentQuizAnswerController {

    @Autowired
    private StudentQuizAnswerService answerService;

    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping
    public ResponseEntity<StudentQuizAnswerDto> submit(@RequestBody StudentQuizAnswerDto dto) {
        return ResponseEntity.ok(answerService.submitAnswer(dto));
    }

    @PreAuthorize("hasRole('TEACHER')")
    @GetMapping("/question/{questionId}")
    public ResponseEntity<List<StudentQuizAnswerDto>> getByQuestion(@PathVariable Long questionId) {
        return ResponseEntity.ok(answerService.getAnswersByQuestion(questionId));
    }

    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<StudentQuizAnswerDto>> getByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(answerService.getAnswersByStudent(studentId));
    }
}
