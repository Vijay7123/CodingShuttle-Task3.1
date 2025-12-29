package com.maverick.tasks.Task3_1.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ProfessorDTO {

    private Long id;

    @NotBlank(message = "Title is required")
    @Size(min=2,max = 50,message = "Title must be between 2 and 50 characters")
    private String title;

    private List<Long> subjectIds;
    private List<Long> studentIds;



}
