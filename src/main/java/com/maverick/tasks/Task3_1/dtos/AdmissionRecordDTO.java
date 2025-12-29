package com.maverick.tasks.Task3_1.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdmissionRecordDTO {

    private Long id;

    @NotNull(message = "Fees is required")
    @Min(value = 0, message = "Fees must be non-negative")
    private Integer fees;

    @NotNull(message = "Student ID is required")
    private Long studentId;


}
