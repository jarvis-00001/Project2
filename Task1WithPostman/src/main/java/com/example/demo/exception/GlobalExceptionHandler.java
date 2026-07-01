package com.example.demo.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmployeeNotFoundException.class)
    public Map<String, Object> handleEmployeeNotFound(EmployeeNotFoundException ex) {

        Map<String, Object> map = new HashMap<>();

        map.put("Status", HttpStatus.NOT_FOUND.value());
        map.put("Message", ex.getMessage());

        return map;
    }

    @ExceptionHandler(InvalidDesignationException.class)
    public Map<String, Object> handleInvalidDesignation(InvalidDesignationException ex) {

        Map<String, Object> map = new HashMap<>();

        map.put("Status", HttpStatus.BAD_REQUEST.value());
        map.put("Message", ex.getMessage());

        return map;
    }

    @ExceptionHandler(InvalidPercentageException.class)
    public Map<String, Object> handleInvalidPercentage(InvalidPercentageException ex) {

        Map<String, Object> map = new HashMap<>();

        map.put("Status", HttpStatus.BAD_REQUEST.value());
        map.put("Message", ex.getMessage());

        return map;
    }

}