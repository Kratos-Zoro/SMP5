package com.ey.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ey.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long>{
	Optional<User> findById(Long id);

	Optional<User> findByEmail(String email);

	User findByName(String name);
}
