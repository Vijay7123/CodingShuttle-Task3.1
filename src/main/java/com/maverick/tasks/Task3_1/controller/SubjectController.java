package com.maverick.tasks.Task3_1.controller;

import com.maverick.tasks.Task3_1.advices.ApiResponse;
import com.maverick.tasks.Task3_1.dtos.SubjectsDTO;
import com.maverick.tasks.Task3_1.services.SubjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/subjects")
@RequiredArgsConstructor
public class SubjectController {

    private final SubjectService subjectService;

    @PostMapping
    public ResponseEntity<ApiResponse<SubjectsDTO>> createSubject(
            @Valid @RequestBody SubjectsDTO dto) {

        return ResponseEntity.ok(
                new ApiResponse<>(subjectService.createSubject(dto)));
    }
}
