package com.ey.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ey.entity.Doubt;

@Repository
public interface DoubtRepository extends JpaRepository<Doubt, Long> {
}


