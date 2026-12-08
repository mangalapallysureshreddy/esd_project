package com.erp.course.controller;

import com.erp.course.dto.*;
import com.erp.course.service.CourseService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CourseController {
    private final CourseService service;

    public CourseController(CourseService service) { this.service = service; }

    @GetMapping("/courses")
    public List<CourseResponse> courses() { return service.findAll(); }

    @GetMapping("/specialisations")
    public List<SpecialisationResponse> specialisations() { return service.findSpecialisations(); }

    @GetMapping("/time-slots")
    public List<String> timeSlots() { return TimeSlots.ALL; }

    @PostMapping("/courses")
    @ResponseStatus(HttpStatus.CREATED)
    public CourseResponse create(@Valid @RequestBody CourseRequest request) {
        return service.create(request);
    }
}
