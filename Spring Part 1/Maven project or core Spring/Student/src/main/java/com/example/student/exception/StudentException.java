package com.example.student.exception;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class StudentException extends RuntimeException {

    public StudentException(Long id) {
        super("Could not found id " + id);
    }

    public StudentException(String msg) {
        super(msg);
        System.err.println("Not able to found student with given details: " + msg);
    }
}
