	package com.ey.service;
	
	import java.util.List;
	import java.util.stream.Collectors;
	
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;
	
	import com.ey.dto.AttendanceDto;
	import com.ey.entity.Attendance;
	import com.ey.entity.User;
	import com.ey.repository.AttendanceRepository;
	import com.ey.repository.UserRepository;
	
	@Service
	public class AttendanceServiceImpl implements AttendanceService{
	
		 @Autowired
		    private AttendanceRepository attendanceRepo;
	
		    @Autowired
		    private UserRepository userRepo;
	
		    // Convert Attendance entity to DTO
		    private AttendanceDto toDto(Attendance attendance) {
		        return new AttendanceDto(
		                attendance.getId(),
		                attendance.getDate(),
		                attendance.getTime(),
		                attendance.getStudent() != null ? attendance.getStudent().getId() : null,
		                attendance.getStatus()
		        );
		    }
	
		    // Convert DTO to Attendance entity
		    private Attendance toEntity(AttendanceDto dto) {
		        Attendance attendance = new Attendance();
		        attendance.setDate(dto.getDate());
		        attendance.setTime(dto.getTime());
		        attendance.setStatus(dto.getStatus());
	
		        if (dto.getUserId() != null) {
		            User student = userRepo.findById(dto.getUserId())
		                    .orElseThrow(() -> new RuntimeException("User not found with id: " + dto.getUserId()));
		            attendance.setStudent(student);
		        }
	
		        return attendance;
		    }
	
		    @Override
		    public AttendanceDto createAttendance(AttendanceDto dto) {
		        Attendance attendance = toEntity(dto);
		        Attendance saved = attendanceRepo.save(attendance);
		        return toDto(saved);
		    }
	
		    @Override
		    public List<AttendanceDto> getAll() {
		        return attendanceRepo.findAll().stream()
		                .map(this::toDto)
		                .collect(Collectors.toList());
		    }
	
		    @Override
		    public AttendanceDto getById(Long id) {
		        Attendance attendance = attendanceRepo.findById(id)
		                .orElseThrow(() -> new RuntimeException("Attendance not found with id: " + id));
		        return toDto(attendance);
		    }
	
		    @Override
		    public AttendanceDto update(Long id, AttendanceDto dto) {
		        Attendance existing = attendanceRepo.findById(id)
		                .orElseThrow(() -> new RuntimeException("Attendance not found with id: " + id));
	
		        existing.setDate(dto.getDate());
		        existing.setTime(dto.getTime());
		        existing.setStatus(dto.getStatus());
	
		        if (dto.getUserId() != null) {
		            User student = userRepo.findById(dto.getUserId())
		                    .orElseThrow(() -> new RuntimeException("User not found with id: " + dto.getUserId()));
		            existing.setStudent(student);
		        }
	
		        Attendance updated = attendanceRepo.save(existing);
		        return toDto(updated);
		    }
	
		    @Override
		    public void delete(Long id) {
		        Attendance existing = attendanceRepo.findById(id)
		                .orElseThrow(() -> new RuntimeException("Attendance not found with id: " + id));
		        attendanceRepo.delete(existing);
		    }
	
		
		
	}
