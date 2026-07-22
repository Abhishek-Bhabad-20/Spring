package com.example.student.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "tb_student")
@Getter 
@Setter 
@NoArgsConstructor 
@ToString
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Student Name Is Missing")
    @Size(min = 5, message = "Name must have 5 letters")
    private String name;

    @Email(message = "Please provide proper email format")
    private String email;

    @NotBlank(message = "Course is missing")
    private String course;

    private String status;

    public Student(
            @NotBlank(message = "Student Name Is Missing") @Size(min = 5, message = "Name must have 5 letters") String name,
            @Email(message = "Please provide proper email format") String email,
            @NotBlank(message = "Course is missing") String course
    ) {
        this.name = name;
        this.email = email;
        this.course = course;
    }
}
