//JobPostDTO → for “Post new job”
package com.backend.dtos;

import com.backend.entities.JobType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class JobPostDTO {
    @NotNull(message = "Company ID cannot be null")
    private Long companyId;

    @NotBlank(message = "Job title cannot be blank")
    private String title;

    @NotBlank(message = "Description cannot be blank")
    private String description;

    @Positive(message = "Salary must be positive")
    private int salary;

    @NotBlank(message = "Location cannot be blank")
    private String location;

    @NotNull(message = "Job type cannot be null")
    private JobType jobType;
}
