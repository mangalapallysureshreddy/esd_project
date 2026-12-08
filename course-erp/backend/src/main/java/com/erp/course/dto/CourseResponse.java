package com.erp.course.dto;

import com.erp.course.entity.Course;
import com.erp.course.entity.CourseSchedule;
import java.time.DayOfWeek;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public record CourseResponse(Long id, String courseCode, String name, String description, Integer credits,
                             Integer capacity, String specialisation, List<Slot> schedules,
                             List<String> prerequisites) {

    public record Slot(DayOfWeek dayOfWeek, String timeSlot, String room, String building) {
        static Slot from(CourseSchedule s) {
            return new Slot(s.getDayOfWeek(), s.getTimeSlot(), s.getRoom(), s.getBuilding());
        }
    }

    public static CourseResponse from(Course c) {
        return new CourseResponse(c.getId(), c.getCourseCode(), c.getName(), c.getDescription(), c.getCredits(),
                c.getCapacity(),
                c.getSpecialisations().stream().map(l -> l.getSpecialisation().getName()).sorted()
                        .collect(Collectors.joining(", ")),
                c.getSchedules().stream()
                        .sorted(Comparator.comparing(CourseSchedule::getDayOfWeek)
                                .thenComparing(CourseSchedule::getTimeSlot))
                        .map(Slot::from).toList(),
                c.getPrerequisites().stream().map(l -> l.getPrerequisite().getCourseCode()).sorted().toList());
    }
}
