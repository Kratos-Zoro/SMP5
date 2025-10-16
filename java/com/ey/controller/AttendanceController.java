package com.ey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.ey.dto.AttendanceDto;
import com.ey.service.AttendanceService;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

	@Autowired
	private AttendanceService attserv;
	
	@PreAuthorize("hasRole('TEACHER')")
	@PostMapping
	public ResponseEntity<AttendanceDto> create(@RequestBody AttendanceDto dto) {
		return ResponseEntity.ok(attserv.createAttendance(dto));
	}
	
	@PreAuthorize("hasRole('TEACHER')")
	@GetMapping
	public ResponseEntity<List<AttendanceDto>> getAll() {
		return ResponseEntity.ok(attserv.getAll());
	}

	@PreAuthorize("hasRole('TEACHER')")
	@GetMapping("/{id}")
	public ResponseEntity<AttendanceDto> getById(@PathVariable Long id) {
		return ResponseEntity.ok(attserv.getById(id));
	}
	
	@PreAuthorize("hasRole('TEACHER')")
	@PutMapping("/{id}")
	public ResponseEntity<AttendanceDto> update(@PathVariable Long id, @RequestBody AttendanceDto dto) {
		return ResponseEntity.ok(attserv.update(id, dto));
	}
	
	@PreAuthorize("hasRole('TEACHER')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		attserv.delete(id);
		return ResponseEntity.noContent().build();
	}
}
