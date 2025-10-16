package com.ey.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ey.dto.UserDto;
import com.ey.entity.User;
import com.ey.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository UserRepo;
	
	private UserDto toDto(User user) {
	        return new UserDto(user.getId(), user.getName(), user.getPassword(), user.getEmail(), user.getRole());
	    }

	private User toEntity(UserDto dto) {
	        User user = new User();
	        user.setId(dto.getId());
	        user.setName(dto.getName());
	        user.setPassword(dto.getPassword());
	        user.setEmail(dto.getEmail());
	        user.setRole(dto.getRole());
	        return user;
	    }
	
	@Override
	public UserDto getUser(UserDto dto) {
		return toDto(UserRepo.save(toEntity(dto)));
	}

	@Override
	public List<UserDto> getAllUsers() {
		return UserRepo.findAll().stream()
				.map(this::toDto)
				.collect(Collectors.toList());
	}

	 @Override
	    public UserDto getUserById(Long id) {
	        return UserRepo.findById(id)
	                .map(this::toDto)
	                .orElseThrow(() -> new RuntimeException("User not found with id " + id));
	    }

	@Override
	public UserDto updateUser(Long id, UserDto dto) {
		User user = UserRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + id));
        user.setName(dto.getName());
        user.setPassword(dto.getPassword());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
        return toDto(UserRepo.save(user));
	}
	
	
	
	
	

//	@Override
//	public User addUser(User user) {
//		return UserRepo.save(user);
//	}
//
//	@Override
//	public Optional<User> getUser(Long id) {
//		return UserRepo.findById(id);
//	}
//
//	@Override
//	public List<User> getAllUser() {
//		return UserRepo.findAll();
//	}
//
//	@Override
//	public User updateUser(User user) {
//		return UserRepo.save(user);
//	}
//
	@Override
	public void deleteUser(Long id) {
		UserRepo.deleteById(id);	
	}

		
}
