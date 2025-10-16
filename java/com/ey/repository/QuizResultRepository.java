package com.ey.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ey.entity.QuizResult;

@Repository
public interface QuizResultRepository extends JpaRepository<QuizResult, Long> {
    List<QuizResult> findByStudentId(Long studentId);
    List<QuizResult> findByQuizId(Long quizId);
    List<QuizResult> findByStudentIdAndQuizId(Long studentId, Long quizId);

    @Query("SELECT DISTINCT q.quizId FROM QuizResult q WHERE q.studentId = :studentId")
    List<Long> findDistinctQuizIdsByStudentId(@Param("studentId") Long studentId);
}

//package com.ey.repository;
//
//import com.ey.entity.QuizResult;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//
//@Repository
//public interface QuizResultRepository extends JpaRepository<QuizResult, Long> {
//    List<QuizResult> findByStudentId(Long studentId);
//    List<QuizResult> findByQuizId(Long quizId);
//    List<QuizResult> findByStudentIdAndQuizId(Long studentId, Long quizId);
//    List<Long> findDistinctQuizIdsByStudentId(Long studentId);
//}