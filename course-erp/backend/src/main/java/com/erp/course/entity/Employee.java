package com.erp.course.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "employees")
public class Employee {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    private Long id;

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name = "last_name", length = 50)
    private String lastName;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(length = 50)
    private String title;

    @Column(name = "photograph_path")
    private String photographPath;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "department")
    private Department department;

    public String getFullName() { return lastName == null ? firstName : firstName + " " + lastName; }
    public String getEmail() { return email; }
    public Department getDepartment() { return department; }
}
