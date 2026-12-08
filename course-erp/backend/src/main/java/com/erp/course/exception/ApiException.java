package com.erp.course.exception;

import org.springframework.http.HttpStatus;

/** An expected error. It carries the HTTP status that the client receives. */
public class ApiException extends RuntimeException {
    private final HttpStatus status;

    public ApiException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() { return status; }
}
