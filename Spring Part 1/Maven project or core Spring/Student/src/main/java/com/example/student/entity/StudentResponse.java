package com.example.student.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor
public class StudentResponse {
    private int statusCode;
    private String statusMsg;
    private LocalDate responseDate;
}
