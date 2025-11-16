package com.student.student.management.controller;

import com.student.student.management.dto.StudentException;
import com.student.student.management.dto.StudentResponse;
import com.student.student.management.exception.AgeValidationException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.CannotCreateTransactionException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class StudentControllerAdvice {
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<StudentResponse> handleInternalServerError(ConstraintViolationException exception) {
        //return "Check your Payload. \n Message: "+exception.getMessage();
        StudentResponse response = new StudentResponse();
        StudentException ex = new StudentException(String.format("""
                Check your Payload.
                Message: %s
                """, exception.getMessage()));
        response.setException(ex);

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(ArithmeticException.class)
    public String handleArithmeticException(ArithmeticException arithmeticException) {
        return "add properly " + arithmeticException.getMessage();
    }

    @ExceptionHandler(CannotCreateTransactionException.class)
    public StudentResponse handleCannotCreateTransactionException(CannotCreateTransactionException exception) {
        StudentResponse response = new StudentResponse();
        StudentException ex = new StudentException("Database is down");
        response.setException(ex);

        return response;
    }

    @ExceptionHandler(AgeValidationException.class)
    public ResponseEntity<StudentResponse> handleInternalServerError(AgeValidationException exception) {
        //return "Check your Payload. \n Message: "+exception.getMessage();
        StudentResponse response = new StudentResponse();
        StudentException ex = new StudentException(String.format("""
                Check your Payload.
                Message: %s
                """, exception.getMessage()));
        response.setException(ex);

        return new ResponseEntity<>(response, HttpStatus.UNPROCESSABLE_ENTITY);
    }
}
