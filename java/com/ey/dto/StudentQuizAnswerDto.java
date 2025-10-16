package com.ey.dto;

public class StudentQuizAnswerDto {

    private Long id;
    private Long questionId;
    private Long studentId;
    private String selectedOption;

    public StudentQuizAnswerDto() {}

    public StudentQuizAnswerDto(Long id, Long questionId, Long studentId, String selectedOption) {
        this.id = id;
        this.questionId = questionId;
        this.studentId = studentId;
        this.selectedOption = selectedOption;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getSelectedOption() {
        return selectedOption;
    }

    public void setSelectedOption(String selectedOption) {
        this.selectedOption = selectedOption;
    }
}

