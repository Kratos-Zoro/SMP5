package com.ey.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ey.entity.QuizQuestion;
import com.ey.entity.User;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuizQuestionRepository extends JpaRepository<QuizQuestion, Long> {

    List<QuizQuestion> findByTeacherId(Long teacherId);

	List<QuizQuestion> findByQuizId(Long quizId);
}
