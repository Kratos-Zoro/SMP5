package com.ey.dto;

public class QuizResultDto {
    private Long questionId;
    private String question;
    private String selectedOption;
    private boolean isCorrect;
	public QuizResultDto(Long questionId, String question, String selectedOption, boolean isCorrect) {
		super();
		this.questionId = questionId;
		this.question = question;
		this.selectedOption = selectedOption;
		this.isCorrect = isCorrect;
	}
	public QuizResultDto() {
		super();
	}
	public Long getQuestionId() {
		return questionId;
	}
	public void setQuestionId(Long questionId) {
		this.questionId = questionId;
	}
	public String getQuestion() {
		return question;
	}
	public void setQuestion(String question) {
		this.question = question;
	}
	public String getSelectedOption() {
		return selectedOption;
	}
	public void setSelectedOption(String selectedOption) {
		this.selectedOption = selectedOption;
	}
	public boolean isCorrect() {
		return isCorrect;
	}
	public void setCorrect(boolean isCorrect) {
		this.isCorrect = isCorrect;
	}
    
    
}
