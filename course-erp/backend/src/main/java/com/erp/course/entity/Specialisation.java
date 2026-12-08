package com.erp.course.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "specialisation")
public class Specialisation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "specialisation_id")
    private Long id;

    @Column(nullable = false, unique = true, length = 10)
    private String code;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 500)
    private String description;

    private Integer year;

    @Column(name = "credits_required")
    private Integer creditsRequired;

    public Long getId() { return id; }
    public String getName() { return name; }
}
