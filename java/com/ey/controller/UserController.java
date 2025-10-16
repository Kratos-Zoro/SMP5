package com.ey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

import com.ey.dto.UserDto;
import com.ey.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
	@Autowired
	private UserService userServ;

	@PreAuthorize("hasRole('STUDENT')")
	@GetMapping("/student")
	public String studentOnly() {
		return "Hello Student!";
	}

	@PreAuthorize("hasRole('TEACHER')")
	@GetMapping("/all")
	public String teacherOnly() {
		return "Hello Teacher!";
	}

	@PostMapping
	public ResponseEntity<UserDto> getUser(@RequestBody UserDto dto) {
		UserDto saved = userServ.getUser(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	@GetMapping
	public ResponseEntity<List<UserDto>> getAllUsers() {
		return ResponseEntity.ok(userServ.getAllUsers());
	}

	@GetMapping("/{id}")
	public ResponseEntity<UserDto> getById(@PathVariable Long id) {
		return ResponseEntity.ok(userServ.getUserById(id));
	}

	@PutMapping("/{id}")
	public ResponseEntity<UserDto> update(@PathVariable Long id, @RequestBody UserDto dto) {
		UserDto updated = userServ.updateUser(id, dto);
		return ResponseEntity.ok(updated);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		userServ.deleteUser(id);
		return ResponseEntity.noContent().build(); // 204 No Content
	}

}
