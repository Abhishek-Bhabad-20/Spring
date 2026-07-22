package com.example.JPAdemo1.Entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor


@Entity
//  Declares that the annotated class is an entity. The annotated entity class must:
//be a non-final top-level class or static inner class,
//have a public or protected constructor with no parameters, and
//have no final methods or persistent instance variables.

// my default table name as class name
@Table(name = "User_Info")  //change table name
public class User {

    @Id // Specifies as primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userId;

    @Column
    private  String userName;
    @Column(name = "UserEmail")
    private  String userMail;
}
