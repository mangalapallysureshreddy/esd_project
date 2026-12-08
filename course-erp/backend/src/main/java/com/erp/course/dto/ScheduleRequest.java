package com.erp.course.dto;

import jakarta.validation.constraints.*;
import java.time.DayOfWeek;

public record ScheduleRequest(
        @NotNull(message = "Day is required") DayOfWeek dayOfWeek,
        @NotBlank(message = "Time is required")
        @Pattern(regexp = TimeSlots.REGEX, message = "Select a time from the list") String timeSlot,
        @NotBlank(message = "Room is required") @Size(max = 20, message = "Room: maximum 20 characters") String room,
        @NotBlank(message = "Building is required")
        @Size(max = 50, message = "Building: maximum 50 characters") String building) {
}
