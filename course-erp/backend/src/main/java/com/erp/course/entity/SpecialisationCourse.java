package com.erp.course.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "specialisation_course")
public class SpecialisationCourse {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "specialisation_id")
    private Specialisation specialisation;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    protected SpecialisationCourse() { }

    SpecialisationCourse(Specialisation specialisation, Course course) {
        this.specialisation = specialisation;
        this.course = course;
    }

    public Specialisation getSpecialisation() { return specialisation; }
}
