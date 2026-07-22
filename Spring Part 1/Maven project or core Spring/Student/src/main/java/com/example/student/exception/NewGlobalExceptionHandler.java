package com.example.student.exception;

import com.example.student.entity.StudentResponse;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDate;

@RestControllerAdvice(annotations = RestController.class)
@Order(1)
public class NewGlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @Override
    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request
    ) {
        // Extract validation error messages cleanly
        String errorMsg = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(java.util.stream.Collectors.joining("; "));

        StudentResponse studentResponse = new StudentResponse();
        studentResponse.setStatusCode(400);
        studentResponse.setStatusMsg("Validation Failed - " + errorMsg);
        studentResponse.setResponseDate(LocalDate.now());
        return new ResponseEntity<>(studentResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(StudentException.class)
    public ResponseEntity<StudentResponse> exceptionHandler(StudentException studentException) {
        StudentResponse studentResponse = new StudentResponse();
        studentResponse.setStatusCode(404);
        studentResponse.setStatusMsg(studentException.getMessage());
        studentResponse.setResponseDate(LocalDate.now());
        return new ResponseEntity<>(studentResponse, HttpStatus.NOT_FOUND);
    }
}
