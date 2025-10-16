
package com.ey.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ey.dto.QuizDto;
import com.ey.dto.QuizQuestionDto;
import com.ey.entity.Quiz;
import com.ey.entity.QuizQuestion;
import com.ey.entity.User;
import com.ey.repository.QuizRepository;
import com.ey.repository.UserRepository;

@Service
public class QuizServiceImpl implements QuizService {

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public QuizDto createQuiz(QuizDto quizDto) {
        Quiz quiz = mapToEntity(quizDto);

        // set quiz reference in each question to avoid null
        if (quiz.getQuestions() != null) {
            quiz.getQuestions().forEach(q -> q.setQuiz(quiz));
        }

        Quiz saved = quizRepository.save(quiz);
        return mapToDto(saved);
    }

    @Override
    public QuizDto getQuizById(Long id) {
        Quiz quiz = quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));
        return mapToDto(quiz);
    }

    @Override
    public List<QuizDto> getAllQuizzes() {
        return quizRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuizDto> getQuizzesByTeacher(Long teacherId) {
        return quizRepository.findByTeacherId(teacherId)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public QuizDto updateQuiz(Long id, QuizDto quizDto) {
        Quiz quiz = quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        quiz.setTitle(quizDto.getTitle());
        quiz.setDescription(quizDto.getDescription());
        quiz.setAssignedAt(quizDto.getAssignedAt());
        quiz.setAvailableFrom(quizDto.getAvailableFrom());
        quiz.setAvailableTo(quizDto.getAvailableTo());
        quiz.setTeacherId(quizDto.getTeacherId());

        Quiz updated = quizRepository.save(quiz);
        return mapToDto(updated);
    }

    @Override
    public void deleteQuiz(Long id) {
        quizRepository.deleteById(id);
    }

    // === MAPPING METHODS ===

    private QuizDto mapToDto(Quiz quiz) {
        QuizDto dto = new QuizDto();
        dto.setId(quiz.getId());
        dto.setTitle(quiz.getTitle());
        dto.setDescription(quiz.getDescription());
        dto.setAssignedAt(quiz.getAssignedAt());
        dto.setAvailableFrom(quiz.getAvailableFrom());
        dto.setAvailableTo(quiz.getAvailableTo());
        dto.setTeacherId(quiz.getTeacherId());

        if (quiz.getQuestions() != null) {
            dto.setQuestions(
                    quiz.getQuestions().stream()
                            .map(q -> {
                                QuizQuestionDto qdto = new QuizQuestionDto();
                                qdto.setId(q.getId());
                                qdto.setQuestion(q.getQuestion());
                                qdto.setOptionA(q.getOptionA());
                                qdto.setOptionB(q.getOptionB());
                                qdto.setOptionC(q.getOptionC());
                                qdto.setOptionD(q.getOptionD());
                                qdto.setCorrectOption(q.getCorrectOption());
                                qdto.setTeacherId(q.getTeacher() != null ? q.getTeacher().getId() : null);
                                return qdto;
                            })
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }

    private Quiz mapToEntity(QuizDto dto) {
        Quiz quiz = new Quiz();
        quiz.setId(dto.getId());
        quiz.setTitle(dto.getTitle());
        quiz.setDescription(dto.getDescription());
        quiz.setAssignedAt(dto.getAssignedAt());
        quiz.setAvailableFrom(dto.getAvailableFrom());
        quiz.setAvailableTo(dto.getAvailableTo());
        quiz.setTeacherId(dto.getTeacherId());

        if (dto.getQuestions() != null) {
            quiz.setQuestions(
                    dto.getQuestions().stream()
                            .map(qdto -> {
                                QuizQuestion q = new QuizQuestion();
                                q.setId(qdto.getId());
                                q.setQuestion(qdto.getQuestion());
                                q.setOptionA(qdto.getOptionA());
                                q.setOptionB(qdto.getOptionB());
                                q.setOptionC(qdto.getOptionC());
                                q.setOptionD(qdto.getOptionD());
                                q.setCorrectOption(qdto.getCorrectOption());

                                // set teacher
                                if (qdto.getTeacherId() != null) {
                                    User teacher = userRepository.findById(qdto.getTeacherId())
                                            .orElseThrow(() -> new RuntimeException("Teacher not found"));
                                    q.setTeacher(teacher);
                                }

                                q.setQuiz(quiz);
                                return q;
                            })
                            .collect(Collectors.toList())
            );
        }

        return quiz;
    }
}


















//package com.ey.service;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.ey.dto.QuizDto;
//import com.ey.dto.QuizQuestionDto;
//import com.ey.entity.Quiz;
//import com.ey.entity.QuizQuestion;
//import com.ey.repository.QuizRepository;
//import com.ey.service.QuizService;
//
//@Service
//public class QuizServiceImpl implements QuizService {
//
//    @Autowired
//    private QuizRepository quizRepository;
//
//    @Override
//    public QuizDto createQuiz(QuizDto quizDto) {
//        Quiz quiz = mapToEntity(quizDto);
//        Quiz saved = quizRepository.save(quiz);
//        return mapToDto(saved);
//    }
//
//    @Override
//    public QuizDto getQuizById(Long id) {
//        Quiz quiz = quizRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Quiz not found"));
//        return mapToDto(quiz);
//    }
//
//    @Override
//    public List<QuizDto> getAllQuizzes() {
//        return quizRepository.findAll()
//                .stream()
//                .map(this::mapToDto)
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    public List<QuizDto> getQuizzesByTeacher(Long teacherId) {
//        return quizRepository.findByTeacherId(teacherId)
//                .stream()
//                .map(this::mapToDto)
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    public QuizDto updateQuiz(Long id, QuizDto quizDto) {
//        Quiz quiz = quizRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Quiz not found"));
//        quiz.setTitle(quizDto.getTitle());
//        quiz.setDescription(quizDto.getDescription());
//        quiz.setAssignedAt(quizDto.getAssignedAt());
//        quiz.setAvailableFrom(quizDto.getAvailableFrom());
//        quiz.setAvailableTo(quizDto.getAvailableTo());
//        quiz.setTeacherId(quizDto.getTeacherId());
//
//        Quiz updated = quizRepository.save(quiz);
//        return mapToDto(updated);
//    }
//
//    @Override
//    public void deleteQuiz(Long id) {
//        quizRepository.deleteById(id);
//    }
//
//    // === MAPPING METHODS ===
//
//    private QuizDto mapToDto(Quiz quiz) {
//        QuizDto dto = new QuizDto();
//        dto.setId(quiz.getId());
//        dto.setTitle(quiz.getTitle());
//        dto.setDescription(quiz.getDescription());
//        dto.setAssignedAt(quiz.getAssignedAt());
//        dto.setAvailableFrom(quiz.getAvailableFrom());
//        dto.setAvailableTo(quiz.getAvailableTo());
//        dto.setTeacherId(quiz.getTeacherId());
//
//        if (quiz.getQuestions() != null) {
//            dto.setQuestions(
//                    quiz.getQuestions().stream()
//                            .map(q -> new QuizQuestionDto(q.getId(), q.getQuestion(), q.getOptionA(), q.getOptionB(),
//                                    q.getOptionC(), q.getOptionD(), null)) // correctOption removed
//                            .collect(Collectors.toList())
//            );
//        }
//
//        return dto;
//    }
//
//    private Quiz mapToEntity(QuizDto dto) {
//        Quiz quiz = new Quiz();
//        quiz.setId(dto.getId());
//        quiz.setTitle(dto.getTitle());
//        quiz.setDescription(dto.getDescription());
//        quiz.setAssignedAt(dto.getAssignedAt());
//        quiz.setAvailableFrom(dto.getAvailableFrom());
//        quiz.setAvailableTo(dto.getAvailableTo());
//        quiz.setTeacherId(dto.getTeacherId());
//
//        if (dto.getQuestions() != null) {
//            quiz.setQuestions(
//                    dto.getQuestions().stream()
//                            .map(q -> new QuizQuestion(q.getId(), q.getQuestion(), q.getOptionA(),
//                                    q.getOptionB(), q.getOptionC(), q.getOptionD(), quiz))
//                            .collect(Collectors.toList())
//            );
//        }
//
//        return quiz;
//    }
//}
