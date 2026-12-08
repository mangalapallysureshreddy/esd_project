package com.erp.course.dto;

import java.util.List;

/** The fixed class periods. They do not overlap. */
public final class TimeSlots {
    public static final List<String> ALL =
            List.of("09:00-10:30", "11:00-12:30", "14:00-15:30", "16:00-17:30");
    public static final String REGEX = "09:00-10:30|11:00-12:30|14:00-15:30|16:00-17:30";

    private TimeSlots() { }
}
