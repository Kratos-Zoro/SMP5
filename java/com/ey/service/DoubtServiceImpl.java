package com.ey.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.ey.dto.DoubtDto;
import com.ey.entity.Doubt;
import com.ey.entity.User;
import com.ey.enums.DoubtStatus;
import com.ey.repository.DoubtRepository;
import com.ey.repository.UserRepository;

@Service
public class DoubtServiceImpl implements DoubtService {

    @Autowired
    private DoubtRepository doubtRepo;

    @Autowired
    private UserRepository userRepo;

    private DoubtDto toDto(Doubt doubt) {
        return new DoubtDto(
                doubt.getId(),
                doubt.getSubject(),
                doubt.getQuestion(),
                doubt.getResponse(),
                doubt.getStudent() != null ? doubt.getStudent().getId() : null,
                doubt.getStatus()
        );
    }

    @Override
    public DoubtDto create(DoubtDto dto) {
        //  Identify logged-in student
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        User student = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found with email: " + email));

        //  Create a new Doubt (student cannot set response/status)
        Doubt doubt = new Doubt();
        doubt.setSubject(dto.getSubject());
        doubt.setQuestion(dto.getQuestion());
        doubt.setResponse(null);
        doubt.setStatus(DoubtStatus.PENDING);
        doubt.setStudent(student);

        //  Save and return
        return toDto(doubtRepo.save(doubt));
    }

    @Override
    public List<DoubtDto> getAll() {
        return doubtRepo.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public DoubtDto getById(Long id) {
        return doubtRepo.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Doubt not found with id: " + id));
    }

    @Override
    public DoubtDto update(Long id, DoubtDto dto) {
        // 🔹 Only TEACHERS call this method
        Doubt existing = doubtRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Doubt not found with id: " + id));

        // Teacher can only change response and status
        existing.setResponse(dto.getResponse());
        existing.setStatus(dto.getStatus());

        // DO NOT change subject/question/student
        return toDto(doubtRepo.save(existing));
    }

    @Override
    public void delete(Long id) {
        Doubt existing = doubtRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Doubt not found with id: " + id));
        doubtRepo.delete(existing);
    }
}





//package com.ey.service;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.ey.dto.DoubtDto;
//import com.ey.entity.Doubt;
//import com.ey.entity.User;
//import com.ey.repository.DoubtRepository;
//import com.ey.repository.UserRepository;
//
//@Service
//public class DoubtServiceImpl implements DoubtService {
//
//    @Autowired
//    private DoubtRepository doubtRepo;
//
//    @Autowired
//    private UserRepository userRepo;
//
//    private DoubtDto toDto(Doubt doubt) {
//        return new DoubtDto(
//                doubt.getId(),
//                doubt.getSubject(),
//                doubt.getQuestion(),
//                doubt.getResponse(),
//                doubt.getStudent() != null ? doubt.getStudent().getId() : null,
//                doubt.getStatus()
//        );
//    }
//
//    private Doubt toEntity(DoubtDto dto) {
//        Doubt doubt = new Doubt();
//        doubt.setSubject(dto.getSubject());
//        doubt.setQuestion(dto.getQuestion());
//        doubt.setResponse(dto.getResponse());
//        doubt.setStatus(dto.getStatus());
//
//        if (dto.getUserId() != null) {
//            User student = userRepo.findById(dto.getUserId())
//                    .orElseThrow(() -> new RuntimeException("User not found with id: " + dto.getUserId()));
//            doubt.setStudent(student);
//        }
//
//        return doubt;
//    }
//
//    @Override
//    public DoubtDto create(DoubtDto dto) {
//        Doubt doubt = toEntity(dto);
//        return toDto(doubtRepo.save(doubt));
//    }
//
//    @Override
//    public List<DoubtDto> getAll() {
//        return doubtRepo.findAll().stream()
//                .map(this::toDto)
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    public DoubtDto getById(Long id) {
//        return doubtRepo.findById(id)
//                .map(this::toDto)
//                .orElseThrow(() -> new RuntimeException("Doubt not found with id: " + id));
//    }
//
//    @Override
//    public DoubtDto update(Long id, DoubtDto dto) {
//        Doubt existing = doubtRepo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Doubt not found with id: " + id));
//
//        existing.setSubject(dto.getSubject());
//        existing.setQuestion(dto.getQuestion());
//        existing.setResponse(dto.getResponse());
//        existing.setStatus(dto.getStatus());
//
//        if (dto.getUserId() != null) {
//            User student = userRepo.findById(dto.getUserId())
//                    .orElseThrow(() -> new RuntimeException("User not found with id: " + dto.getUserId()));
//            existing.setStudent(student);
//        }
//
//        return toDto(doubtRepo.save(existing));
//    }
//
//    @Override
//    public void delete(Long id) {
//        Doubt existing = doubtRepo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Doubt not found with id: " + id));
//        doubtRepo.delete(existing);
//    }
//}
//
//
