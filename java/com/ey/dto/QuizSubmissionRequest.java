package com.ey.dto;

import java.util.List;

public class QuizSubmissionRequest {
    private Long quizId;
    private Long studentId;
    private List<QuizSubmissionDto> submissions;
	public QuizSubmissionRequest(Long quizId, Long studentId, List<QuizSubmissionDto> submissions) {
		super();
		this.quizId = quizId;
		this.studentId = studentId;
		this.submissions = submissions;
	}
	public QuizSubmissionRequest() {
		super();
	}
	public Long getQuizId() {
		return quizId;
	}
	public void setQuizId(Long quizId) {
		this.quizId = quizId;
	}
	public Long getStudentId() {
		return studentId;
	}
	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}
	public List<QuizSubmissionDto> getSubmissions() {
		return submissions;
	}
	public void setSubmissions(List<QuizSubmissionDto> submissions) {
		this.submissions = submissions;
	}

    
}