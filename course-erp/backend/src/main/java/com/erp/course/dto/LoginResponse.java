package com.erp.course.dto;

public record LoginResponse(String token, String name, String email, String role) { }
