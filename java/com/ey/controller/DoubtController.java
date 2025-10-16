package com.ey.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.ey.dto.DoubtDto;
import com.ey.service.DoubtService;

@RestController
@RequestMapping("/api/doubts")
public class DoubtController {

    @Autowired
    private DoubtService doubtService;

    // 🔹 Only STUDENTS can post new doubts
    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping
    public ResponseEntity<DoubtDto> create(@RequestBody DoubtDto dto) {
        return ResponseEntity.ok(doubtService.create(dto));
    }

    // 🔹 Both STUDENTS and TEACHERS can view doubts
    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER')")
    @GetMapping
    public ResponseEntity<List<DoubtDto>> getAll() {
        return ResponseEntity.ok(doubtService.getAll());
    }

    @PreAuthorize("hasAnyRole('STUDENT', 'TEACHER')")
    @GetMapping("/{id}")
    public ResponseEntity<DoubtDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(doubtService.getById(id));
    }

    // 🔹 Only TEACHERS can update (respond or change status)
    @PreAuthorize("hasRole('TEACHER')")
    @PutMapping("/{id}")
    public ResponseEntity<DoubtDto> update(@PathVariable Long id, @RequestBody DoubtDto dto) {
        return ResponseEntity.ok(doubtService.update(id, dto));
    }

    // 🔹 Optional: Only TEACHERS can delete a doubt
    @PreAuthorize("hasRole('TEACHER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        doubtService.delete(id);
        return ResponseEntity.noContent().build();
    }
}




//package com.ey.controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import com.ey.dto.DoubtDto;
//import com.ey.service.DoubtService;
//
//@RestController
//@RequestMapping("/api/doubts")
//public class DoubtController {
//
//    @Autowired
//    private DoubtService doubtService;
//
//    @PostMapping
//    public ResponseEntity<DoubtDto> create(@RequestBody DoubtDto dto) {
//        return ResponseEntity.ok(doubtService.create(dto));
//    }
//
//    @GetMapping
//    public ResponseEntity<List<DoubtDto>> getAll() {
//        return ResponseEntity.ok(doubtService.getAll());
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<DoubtDto> getById(@PathVariable Long id) {
//        return ResponseEntity.ok(doubtService.getById(id));
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<DoubtDto> update(@PathVariable Long id, @RequestBody DoubtDto dto) {
//        return ResponseEntity.ok(doubtService.update(id, dto));
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> delete(@PathVariable Long id) {
//        doubtService.delete(id);
//        return ResponseEntity.noContent().build();
//    }
//}
