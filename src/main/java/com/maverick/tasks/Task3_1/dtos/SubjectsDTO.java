package com.maverick.tasks.Task3_1.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubjectsDTO {

    private Long id;

    @NotBlank(message = "Title is required")
    @Size(min=2,max = 50,message = "Title must be between 2 and 50 characters")
    private String title;

    @NotNull(message ="Professor id is required.")
    private Long professorId;

    private List<Long> studentIds;





}
