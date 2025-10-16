package com.ey.service;

import java.util.List;


import org.springframework.stereotype.Service;

import com.ey.dto.UserDto;


@Service
public interface UserService {


	void deleteUser(Long id);

	UserDto getUser(UserDto dto);

	 List<UserDto> getAllUsers();

	 UserDto getUserById(Long id);

	 UserDto updateUser(Long id, UserDto dto);

}
