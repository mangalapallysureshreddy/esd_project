package com.erp.course.entity;

import jakarta.persistence.*;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "courses")
public class Course {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private Long id;

    @Column(name = "course_code", nullable = false, unique = true, length = 12)
    private String courseCode;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 500)
    private String description;

    // year, term and faculty are in the reference UML. Use case 2.2 does not ask for them.
    private Integer year;

    @Column(length = 20)
    private String term;

    @Column(length = 100)
    private String faculty;

    @Column(nullable = false)
    private Integer credits;

    @Column(nullable = false)
    private Integer capacity;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<CourseSchedule> schedules = new LinkedHashSet<>();

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<SpecialisationCourse> specialisations = new LinkedHashSet<>();

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<CoursePrerequisite> prerequisites = new LinkedHashSet<>();

    protected Course() { }

    public Course(String courseCode, String name, String description, Integer credits, Integer capacity) {
        this.courseCode = courseCode;
        this.name = name;
        this.description = description;
        this.credits = credits;
        this.capacity = capacity;
    }

    public void addSchedule(CourseSchedule schedule) {
        schedule.setCourse(this);
        schedules.add(schedule);
    }

    public void addSpecialisation(Specialisation specialisation) {
        specialisations.add(new SpecialisationCourse(specialisation, this));
    }

    public void addPrerequisite(Course prerequisite) {
        prerequisites.add(new CoursePrerequisite(this, prerequisite));
    }

    public Long getId() { return id; }
    public String getCourseCode() { return courseCode; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Integer getCredits() { return credits; }
    public Integer getCapacity() { return capacity; }
    public Set<CourseSchedule> getSchedules() { return schedules; }
    public Set<SpecialisationCourse> getSpecialisations() { return specialisations; }
    public Set<CoursePrerequisite> getPrerequisites() { return prerequisites; }
}
