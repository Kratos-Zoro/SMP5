package com.ey.controller;

import com.ey.dto.QuizQuestionDto;
import com.ey.service.QuizQuestionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizquestion")
public class QuizQuestionController {

    @Autowired
    private QuizQuestionService quizQuestionService;

    @PostMapping
    public QuizQuestionDto createQuestion(@RequestBody QuizQuestionDto dto) {
        return quizQuestionService.createQuestion(dto);
    }

    @GetMapping
    public List<QuizQuestionDto> getAllQuestions() {
        return quizQuestionService.getAllQuestions();
    }

    @GetMapping("/{id}")
    public QuizQuestionDto getQuestionById(@PathVariable Long id) {
        return quizQuestionService.getQuestionById(id);
    }

    @GetMapping("/teacher/{teacherId}")
    public List<QuizQuestionDto> getQuestionsByTeacher(@PathVariable Long teacherId) {
        return quizQuestionService.getQuestionsByTeacher(teacherId);
    }

    @GetMapping("/quiz/{quizId}")
    public List<QuizQuestionDto> getQuestionsByQuiz(@PathVariable Long quizId) {
        return quizQuestionService.getQuestionsByQuiz(quizId);
    }

    @PutMapping("/{id}")
    public QuizQuestionDto updateQuestion(@PathVariable Long id, @RequestBody QuizQuestionDto dto) {
        return quizQuestionService.updateQuestion(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteQuestion(@PathVariable Long id) {
        quizQuestionService.deleteQuestion(id);
    }
}



//package com.ey.controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.ey.dto.QuizQuestionDto;
//import com.ey.service.QuizQuestionService;
//
//@RestController
//@RequestMapping("/api/quizquestion")
//public class QuizQuestionController {
//
//    @Autowired
//    private QuizQuestionService quizQuestionService;
//
//    @PostMapping
//    public QuizQuestionDto createQuestion(@RequestBody QuizQuestionDto dto) {
//        return quizQuestionService.createQuestion(dto);
//    }
//
//    @GetMapping
//    public List<QuizQuestionDto> getAllQuestions() {
//        return quizQuestionService.getAllQuestions();
//    }
//
//    @GetMapping("/teacher/{teacherId}")
//    public List<QuizQuestionDto> getQuestionsByTeacher(@PathVariable Long teacherId) {
//        return quizQuestionService.getQuestionsByTeacher(teacherId);
//    }
//
//    @GetMapping("/{id}")
//    public QuizQuestionDto getQuestionById(@PathVariable Long id) {
//        return quizQuestionService.getQuestionById(id);
//    }
//
//    @DeleteMapping("/{id}")
//    public void deleteQuestion(@PathVariable Long id) {
//        quizQuestionService.deleteQuestion(id);
//    }
//}
//
