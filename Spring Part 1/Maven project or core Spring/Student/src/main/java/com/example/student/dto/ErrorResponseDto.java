package com.example.student.dto;

import org.springframework.http.HttpStatus;
import java.time.LocalDate;

public record ErrorResponseDto(String apiPath, HttpStatus errorCode, String errorMessage, LocalDate errorTime) {
}
