package com.crud.demo.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(departmentException.class)
    public ResponseEntity<errorResponse> handleNotFound(departmentException e) {
        return ResponseEntity.status(404)
                .body(new errorResponse(404, e.getMessage(), LocalDateTime.now()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<errorResponse> handleValidation(MethodArgumentNotValidException e){
        String message = e.getBindingResult().getFieldErrors().stream().map(ex -> ex.getField() + ": "+ ex.getDefaultMessage()).findFirst().orElse("validation failed");

        return ResponseEntity.status(400).body(new errorResponse(400, message, LocalDateTime.now()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<errorResponse> handleAll(Exception ex) {
        return ResponseEntity
                .status(500)
                .body(new errorResponse((500), "Something went wrong.", LocalDateTime.now()));
    }



}