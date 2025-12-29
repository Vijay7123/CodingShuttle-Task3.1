package com.maverick.tasks.Task3_1.controller;

import com.maverick.tasks.Task3_1.advices.ApiResponse;
import com.maverick.tasks.Task3_1.dtos.ProfessorDTO;
import com.maverick.tasks.Task3_1.services.ProfessorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professors")
@RequiredArgsConstructor
public class ProfessorController {

    private final ProfessorService professorService;

    @PostMapping
    public ResponseEntity<ApiResponse<ProfessorDTO>> createProfessor(
            @Valid @RequestBody ProfessorDTO dto) {

        return ResponseEntity.ok(
                new ApiResponse<>(professorService.createProfessor(dto)));
    }

    @PutMapping("/{id}/subjects")
    public ResponseEntity<ApiResponse<ProfessorDTO>> assignSubjects(
            @PathVariable Long id,
            @RequestBody List<Long> subjectIds) {

        return ResponseEntity.ok(
                new ApiResponse<>(professorService.assignSubjects(id, subjectIds)));
    }
}
