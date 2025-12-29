package com.maverick.tasks.Task3_1.dtos;

import jakarta.validation.constraints.NotBlank;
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
public class StudentsDTO {
    private Long id;

    @NotBlank(message ="Name is required.")
    @Size(min =2,max = 50,message = "Name must be between 2 and 50 characters")
    private String name;

    private List<Long> professorIds;
    private List<Long> subjectIds;
    private Long admissionRecordId;
}
