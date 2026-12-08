package com.erp.course.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "course_prerequisite")
public class CoursePrerequisite {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "prerequisite")
    private Course prerequisite;

    @Column
    private String description;

    protected CoursePrerequisite() { }

    CoursePrerequisite(Course course, Course prerequisite) {
        this.course = course;
        this.prerequisite = prerequisite;
    }

    public Course getPrerequisite() { return prerequisite; }
}
