package com.ey.dto;

import java.time.LocalDateTime;
import java.util.List;

public class QuizDto {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime assignedAt;
    private LocalDateTime availableFrom;
    private LocalDateTime availableTo;
    private Long teacherId;
    private List<QuizQuestionDto> questions;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public LocalDateTime getAssignedAt() {
		return assignedAt;
	}
	public void setAssignedAt(LocalDateTime assignedAt) {
		this.assignedAt = assignedAt;
	}
	public LocalDateTime getAvailableFrom() {
		return availableFrom;
	}
	public void setAvailableFrom(LocalDateTime availableFrom) {
		this.availableFrom = availableFrom;
	}
	public LocalDateTime getAvailableTo() {
		return availableTo;
	}
	public void setAvailableTo(LocalDateTime availableTo) {
		this.availableTo = availableTo;
	}
	public Long getTeacherId() {
		return teacherId;
	}
	public void setTeacherId(Long teacherId) {
		this.teacherId = teacherId;
	}
	public List<QuizQuestionDto> getQuestions() {
		return questions;
	}
	public void setQuestions(List<QuizQuestionDto> questions) {
		this.questions = questions;
	}
	public QuizDto(Long id, String title, String description, LocalDateTime assignedAt, LocalDateTime availableFrom,
			LocalDateTime availableTo, Long teacherId, List<QuizQuestionDto> questions) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.assignedAt = assignedAt;
		this.availableFrom = availableFrom;
		this.availableTo = availableTo;
		this.teacherId = teacherId;
		this.questions = questions;
	}
	public QuizDto() {
		super();
	}

    
}


