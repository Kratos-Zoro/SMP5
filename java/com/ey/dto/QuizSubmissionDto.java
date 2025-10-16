package com.ey.dto;

public class QuizSubmissionDto {
    private Long questionId;
    private String selectedOption;
	public QuizSubmissionDto(Long questionId, String selectedOption) {
		super();
		this.questionId = questionId;
		this.selectedOption = selectedOption;
	}
	public QuizSubmissionDto() {
		super();
	}
	public Long getQuestionId() {
		return questionId;
	}
	public void setQuestionId(Long questionId) {
		this.questionId = questionId;
	}
	public String getSelectedOption() {
		return selectedOption;
	}
	public void setSelectedOption(String selectedOption) {
		this.selectedOption = selectedOption;
	}

    
}