package com.project6.crew.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CrewNotFoundException.class)
    public ResponseEntity<String> handleCrewNotFoundException(
            CrewNotFoundException exception) {

        return new ResponseEntity<>(exception.getMessage(),
                HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CrewUnavailableException.class)
    public ResponseEntity<String> handleCrewUnavailableException(
            CrewUnavailableException exception) {

        return new ResponseEntity<>(exception.getMessage(),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(
            MethodArgumentNotValidException exception) {

        Map<String, String> errors = new HashMap<>();

        exception.getBindingResult().getFieldErrors()
                .forEach(error ->
                        errors.put(error.getField(),
                                error.getDefaultMessage()));

        return new ResponseEntity<>(errors,
                HttpStatus.BAD_REQUEST);
    }

}