package com.backend.dtos;

import java.time.LocalDate;
import com.backend.entities.CourseMode;
import com.backend.entities.CourseStatus;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class CourseCreateDTO {

    @NotBlank(message = "Title cannot be blank")
    private String title;

    @NotBlank(message = "Description cannot be blank")
    private String description;

    @Min(value = 0, message = "Fee cannot be negative")
    private double fee;

    @Min(value = 1, message = "Duration must be at least 1 week")
    private int duration;

    @NotNull(message = "Mode is required")
    private CourseMode mode;

    @NotNull(message = "Status is required")
    private CourseStatus status;

    @NotNull(message = "Trainer Id is required")
    private Long trainerId;

    @NotNull(message = "Created date is required")
    private LocalDate createdDate;
}

