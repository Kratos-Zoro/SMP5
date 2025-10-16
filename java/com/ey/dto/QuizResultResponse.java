package com.ey.dto;

import java.util.List;

public class QuizResultResponse {
	
	private int totalQuestions;
	private int correctAnswer;
	private List<QuizResultDto> results;
	public QuizResultResponse(int totalQuestions, int correctAnswer, List<QuizResultDto> results) {
		super();
		this.totalQuestions = totalQuestions;
		this.correctAnswer = correctAnswer;
		this.results = results;
	}
	public QuizResultResponse() {
		super();
	}
	public int getTotalQuestions() {
		return totalQuestions;
	}
	public void setTotalQuestions(int totalQuestions) {
		this.totalQuestions = totalQuestions;
	}
	public int getCorrectAnswer() {
		return correctAnswer;
	}
	public void setCorrectAnswer(int correctAnswer) {
		this.correctAnswer = correctAnswer;
	}
	public List<QuizResultDto> getResults() {
		return results;
	}
	public void setResults(List<QuizResultDto> results) {
		this.results = results;
	}
	
}
