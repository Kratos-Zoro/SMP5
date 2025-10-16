package com.ey.dto;

import com.ey.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserDto {
	private Long id;
	
	@NotBlank(message="Must give username")
	private String name;
	
	@Column(unique = true,nullable = false)
	@Size(min=6)
	private String password;
	
	@Email(message="Invalid email format")
	private String email;
	
	@Enumerated(EnumType.STRING)
	private Role role;

	public UserDto(Long id, @NotBlank(message = "Must give username") String name, @Size(min = 6) String password,
			@Email(message = "Invalid email format") String email, Role role) {
		super();
		this.id = id;
		this.name = name;
		this.password = password;
		this.email = email;
		this.role = role;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public UserDto() {
		super();
	}
	
	
}
