package com.erp.course.service;

import com.erp.course.dto.*;
import com.erp.course.entity.Course;
import com.erp.course.entity.CourseSchedule;
import com.erp.course.entity.Specialisation;
import com.erp.course.exception.ApiException;
import com.erp.course.repository.*;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CourseService {
    private final CourseRepository courses;
    private final CourseScheduleRepository schedules;
    private final SpecialisationRepository specialisations;

    public CourseService(CourseRepository courses, CourseScheduleRepository schedules,
                         SpecialisationRepository specialisations) {
        this.courses = courses;
        this.schedules = schedules;
        this.specialisations = specialisations;
    }

    @Transactional(readOnly = true)
    public List<CourseResponse> findAll() {
        return courses.findAll(Sort.by("courseCode")).stream().map(CourseResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public List<SpecialisationResponse> findSpecialisations() {
        return specialisations.findAll(Sort.by("name")).stream()
                .map(s -> new SpecialisationResponse(s.getId(), s.getName())).toList();
    }

    @Transactional
    public CourseResponse create(CourseRequest request) {
        String code = request.courseCode().trim().toUpperCase(Locale.ROOT);
        if (courses.existsByCourseCodeIgnoreCase(code)) {
            throw new ApiException(HttpStatus.CONFLICT, "Course code " + code + " already exists");
        }
        Specialisation specialisation = specialisations.findById(request.specialisationId())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Specialisation not found"));

        validateSchedules(request.schedules());

        String description = request.description() == null || request.description().isBlank()
                ? null : request.description().trim();
        Course course = new Course(code, request.name().trim(), description,
                request.credits(), request.capacity());
        course.addSpecialisation(specialisation);

        request.schedules().forEach(s -> course.addSchedule(
                new CourseSchedule(s.dayOfWeek(), s.timeSlot(), normalise(s.room()), normalise(s.building()))));

        Set<Long> ids = request.prerequisiteIds() == null ? Set.of() : request.prerequisiteIds();
        List<Course> found = courses.findAllById(ids);
        if (found.size() != ids.size()) {
            throw new ApiException(HttpStatus.NOT_FOUND, "One or more prerequisite courses do not exist");
        }
        found.forEach(course::addPrerequisite);

        return CourseResponse.from(courses.save(course));
    }

    private void validateSchedules(List<ScheduleRequest> slots) {
        Set<String> used = new HashSet<>();
        for (ScheduleRequest slot : slots) {
            // The same course cannot have two classes at the same time.
            if (!used.add(slot.dayOfWeek() + " " + slot.timeSlot())) {
                throw new ApiException(HttpStatus.BAD_REQUEST,
                        "The course has two classes on " + slot.dayOfWeek() + " at " + slot.timeSlot());
            }
            // A room cannot hold two courses at the same time.
            schedules.findFirstByDayOfWeekAndTimeSlotAndRoomIgnoreCaseAndBuildingIgnoreCase(
                    slot.dayOfWeek(), slot.timeSlot(), normalise(slot.room()), normalise(slot.building()))
                    .ifPresent(clash -> {
                        throw new ApiException(HttpStatus.CONFLICT, "Room " + clash.getRoom() + " ("
                                + clash.getBuilding() + ") is already booked by "
                                + clash.getCourse().getCourseCode() + " at that time");
                    });
        }
    }

    private String normalise(String text) {
        return text.trim().toUpperCase(Locale.ROOT);
    }
}
