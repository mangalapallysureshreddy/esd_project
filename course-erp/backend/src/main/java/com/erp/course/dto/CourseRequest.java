package com.erp.course.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;
import java.util.Set;

public record CourseRequest(
        @NotBlank(message = "Course code is required")
        @Pattern(regexp = "\\s*[A-Za-z]{2,4}[0-9]{3}[A-Za-z]?\\s*", message = "Use a code such as CSE513 or CSE513B")
        String courseCode,

        @NotBlank(message = "Course name is required")
        @Size(max = 100, message = "Name: maximum 100 characters")
        String name,

        @Size(max = 500, message = "Description: maximum 500 characters")
        String description,

        @NotNull(message = "Credits are required")
        @Min(value = 1, message = "Credits: minimum 1") @Max(value = 6, message = "Credits: maximum 6")
        Integer credits,

        @NotNull(message = "Capacity is required")
        @Min(value = 1, message = "Capacity: minimum 1") @Max(value = 500, message = "Capacity: maximum 500")
        Integer capacity,

        @NotNull(message = "Specialisation is required")
        Long specialisationId,

        @NotEmpty(message = "Add at least one schedule slot")
        List<@NotNull(message = "A slot cannot be empty") @Valid ScheduleRequest> schedules,

        Set<@NotNull(message = "A prerequisite id cannot be empty") Long> prerequisiteIds) {
}
