package com.Lead.Generation.GlobalExceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.Lead.Generation.Exceptions.DuplicateStrangerException;
import com.Lead.Generation.Exceptions.StrangerNotFoundException;

@RestControllerAdvice
public class GlobalExceptionalHandler {

    @ExceptionHandler(DuplicateStrangerException.class)
    public ResponseEntity<String> handleDuplicateStrangerException(DuplicateStrangerException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }

    @ExceptionHandler(StrangerNotFoundException.class)
    public ResponseEntity<String> handleStrangerNotFoundException(StrangerNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGenericExceptions(Exception ex) {
        return ResponseEntity.internalServerError().body("Something went wrong !!");
    }

}
