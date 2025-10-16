package com.ey.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ey.entity.Attendance;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance,Long>{

}
