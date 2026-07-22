package com.example.oneToOneMapping.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="courses")
@Data
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cid;
    private String tittle;

    public Course(String tittle) {
        this.tittle = tittle;
    }
}
