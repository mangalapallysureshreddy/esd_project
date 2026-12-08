package com.erp.course.service;

import com.erp.course.dto.LoginResponse;
import com.erp.course.entity.Employee;
import com.erp.course.exception.ApiException;
import com.erp.course.repository.EmployeeRepository;
import com.erp.course.security.GoogleTokenVerifier;
import com.erp.course.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private static final String ADMIN_DEPARTMENT = "Admin";

    private final GoogleTokenVerifier google;
    private final EmployeeRepository employees;
    private final JwtService jwt;

    public AuthService(GoogleTokenVerifier google, EmployeeRepository employees, JwtService jwt) {
        this.google = google;
        this.employees = employees;
        this.jwt = jwt;
    }

    public LoginResponse login(String credential) {
        String email = google.verifiedEmail(credential);
        Employee employee = employees.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ApiException(HttpStatus.FORBIDDEN,
                        "This Google account is not registered as an employee"));
        String role = ADMIN_DEPARTMENT.equalsIgnoreCase(employee.getDepartment().getName()) ? "ADMIN" : "USER";
        return new LoginResponse(jwt.createToken(employee.getEmail(), role),
                employee.getFullName(), employee.getEmail(), role);
    }
}
