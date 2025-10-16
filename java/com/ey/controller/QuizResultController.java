package com.ey.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.dto.QuizResultResponse;
import com.ey.dto.QuizSubmissionRequest;
import com.ey.service.QuizResultService;

@RestController
@RequestMapping("/api/results")
public class QuizResultController {

    @Autowired
    private QuizResultService quizResultService;

    @PostMapping("/submit")
    public ResponseEntity<QuizResultResponse> submitQuiz(@RequestBody QuizSubmissionRequest request) {
        QuizResultResponse result = quizResultService.evaluateAndSaveResult(request);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{studentId}/{quizId}")
    public ResponseEntity<QuizResultResponse> getResult(
            @PathVariable Long studentId,
            @PathVariable Long quizId) {
        QuizResultResponse result = quizResultService.getResultForStudent(studentId, quizId);
        return ResponseEntity.ok(result);
    }

    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER')")
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<QuizResultResponse>> getAllResultsForStudent(@PathVariable Long studentId) {
        List<QuizResultResponse> results = quizResultService.getAllResultsForStudent(studentId);
        return ResponseEntity.ok(results);
    }
}





//package com.ey.controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.ey.dto.QuizResultResponse;
//import com.ey.dto.QuizSubmissionRequest;
//import com.ey.service.QuizResultService;
//
//@RestController
//@RequestMapping("/api/results")
//public class QuizResultController {
//
//    @Autowired
//    private QuizResultService quizResultService;
//
//    //sStudent submits quiz
//    @PostMapping("/submit")
//    public ResponseEntity<QuizResultResponse> submitQuiz(@RequestBody QuizSubmissionRequest request) {
//        QuizResultResponse result = quizResultService.evaluateAndSaveResult(request);
//        return ResponseEntity.ok(result);
//    }
//
//    //Get student result
//    @GetMapping("/{studentId}/{quizId}")
//    public ResponseEntity<QuizResultResponse> getResult(
//            @PathVariable Long studentId,
//            @PathVariable Long quizId) {
//        QuizResultResponse result = quizResultService.getResultForStudent(studentId, quizId);
//        return ResponseEntity.ok(result);
//    }
//    
//    @PreAuthorize("hasRole('TEACHER')")
//    @GetMapping("/student/{studentId}")
//    public ResponseEntity<List<QuizResultResponse>> getAllResultsForStudent(@PathVariable Long studentId) {
//        List<QuizResultResponse> results = quizResultService.getAllResultsForStudent(studentId);
//        return ResponseEntity.ok(results);
//    }
//}
