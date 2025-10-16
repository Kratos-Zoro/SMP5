package com.ey.entity;

import com.ey.enums.DoubtStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Doubt {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String subject;
	private String question;
	private String response;
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User student;
	
	
	@Enumerated(EnumType.STRING)
	private DoubtStatus status;


	public Doubt(Long id, String subject, String question, String response, User student, DoubtStatus status) {
		super();
		this.id = id;
		this.subject = subject;
		this.question = question;
		this.response = response;
		this.student = student;
		this.status = status;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getSubject() {
		return subject;
	}


	public void setSubject(String subject) {
		this.subject = subject;
	}


	public String getQuestion() {
		return question;
	}


	public void setQuestion(String question) {
		this.question = question;
	}


	public String getResponse() {
		return response;
	}


	public void setResponse(String response) {
		this.response = response;
	}


	public User getStudent() {
		return student;
	}


	public void setStudent(User student) {
		this.student = student;
	}


	public DoubtStatus getStatus() {
		return status;
	}


	public void setStatus(DoubtStatus status) {
		this.status = status;
	}


	public Doubt() {
		super();
	}
	
}
