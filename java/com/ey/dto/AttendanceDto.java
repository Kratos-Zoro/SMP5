package com.ey.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import com.ey.enums.Status;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class AttendanceDto {
	private Long id;
	private LocalDate date;
	private LocalTime time;
	private Long userId;
	
	@Enumerated(EnumType.STRING)
	private Status status;

	
	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public LocalDate getDate() {
		return date;
	}


	public void setDate(LocalDate date) {
		this.date = date;
	}


	public LocalTime getTime() {
		return time;
	}


	public void setTime(LocalTime time) {
		this.time = time;
	}


	public Long getUserId() {
		return userId;
	}


	public void setUserId(Long userId) {
		this.userId = userId;
	}


	public Status getStatus() {
		return status;
	}


	public void setStatus(Status status) {
		this.status = status;
	}


	public AttendanceDto(Long id, LocalDate date, LocalTime time, Long userId, Status status) {
		super();
		this.id = id;
		this.date = date;
		this.time = time;
		this.userId = userId;
		this.status = status;
	}


	public AttendanceDto() {
		super();
	}

	
	
	
}
