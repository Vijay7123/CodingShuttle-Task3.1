package com.maverick.tasks.Task3_1.controller;

import com.maverick.tasks.Task3_1.advices.ApiResponse;
import com.maverick.tasks.Task3_1.dtos.StudentsDTO;
import com.maverick.tasks.Task3_1.services.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    // 1️⃣ CREATE STUDENT + ADMISSION
    @PostMapping
    public ResponseEntity<ApiResponse<StudentsDTO>> createStudent(
            @Valid @RequestBody StudentsDTO dto,
            @RequestParam(required = false) Integer fees) {

        return ResponseEntity.ok(
                new ApiResponse<>(studentService.createStudent(dto, fees)));
    }

    // 2️⃣ ASSIGN PROFESSORS
    @PutMapping("/{id}/professors")
    public ResponseEntity<ApiResponse<StudentsDTO>> assignProfessors(
            @PathVariable Long id,
            @RequestBody List<Long> professorIds) {

        return ResponseEntity.ok(
                new ApiResponse<>(studentService.assignProfessors(id, professorIds)));
    }

    // 3️⃣ ASSIGN SUBJECTS
    @PutMapping("/{id}/subjects")
    public ResponseEntity<ApiResponse<StudentsDTO>> assignSubjects(
            @PathVariable Long id,
            @RequestBody List<Long> subjectIds) {

        return ResponseEntity.ok(
                new ApiResponse<>(studentService.assignSubjects(id, subjectIds)));
    }
}
