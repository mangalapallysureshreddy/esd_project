package com.erp.course.entity;

import jakarta.persistence.*;
import java.time.DayOfWeek;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "course_schedule")
public class CourseSchedule {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    @Column(name = "time", nullable = false, length = 11)
    private String timeSlot;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "day", nullable = false, length = 10)
    private DayOfWeek dayOfWeek;

    @Column(nullable = false, length = 20)
    private String room;

    @Column(nullable = false, length = 50)
    private String building;

    protected CourseSchedule() { }

    public CourseSchedule(DayOfWeek dayOfWeek, String timeSlot, String room, String building) {
        this.dayOfWeek = dayOfWeek;
        this.timeSlot = timeSlot;
        this.room = room;
        this.building = building;
    }

    void setCourse(Course course) { this.course = course; }
    public Course getCourse() { return course; }
    public DayOfWeek getDayOfWeek() { return dayOfWeek; }
    public String getTimeSlot() { return timeSlot; }
    public String getRoom() { return room; }
    public String getBuilding() { return building; }
}
