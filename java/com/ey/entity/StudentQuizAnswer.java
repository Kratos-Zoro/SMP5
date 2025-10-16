package com.ey.entity;

import org.aspectj.weaver.patterns.TypePatternQuestions.Question;

import jakarta.persistence.*;

@Entity
public class StudentQuizAnswer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String selectedOption;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;

    @ManyToOne
    @JoinColumn(name = "quiz_question_id")
    private QuizQuestion question;

    public StudentQuizAnswer() {}

	public StudentQuizAnswer(Long id, String selectedOption, User student, QuizQuestion question) {
		super();
		this.id = id;
		this.selectedOption = selectedOption;
		this.student = student;
		this.question = question;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSelectedOption() {
		return selectedOption;
	}

	public void setSelectedOption(String selectedOption) {
		this.selectedOption = selectedOption;
	}

	public User getStudent() {
		return student;
	}

	public void setStudent(User student) {
		this.student = student;
	}

	public QuizQuestion getQuestion() {
		return question;
	}

	public void setQuestion(QuizQuestion question) {
		this.question = question;
	}
    

}
