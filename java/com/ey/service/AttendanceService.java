package com.ey.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ey.dto.AttendanceDto;

@Service
public interface AttendanceService {
	void delete(Long id);

	AttendanceDto createAttendance(AttendanceDto dto);

	List<AttendanceDto> getAll();

	AttendanceDto getById(Long id);

	AttendanceDto update(Long id, AttendanceDto dto);

}
