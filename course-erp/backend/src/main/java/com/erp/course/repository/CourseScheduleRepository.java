package com.erp.course.repository;

import com.erp.course.entity.CourseSchedule;
import java.time.DayOfWeek;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseScheduleRepository extends JpaRepository<CourseSchedule, Long> {
    Optional<CourseSchedule> findFirstByDayOfWeekAndTimeSlotAndRoomIgnoreCaseAndBuildingIgnoreCase(
            DayOfWeek dayOfWeek, String timeSlot, String room, String building);
}
