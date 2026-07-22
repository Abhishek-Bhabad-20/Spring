package com.example.student.services;

import com.example.student.entity.Student;
import java.util.List;

public interface StudentServiceInterface {

    Student addStudent(Student student);
    Student searchStudentOnBasisId(Long id);
    Student deleteStudentById(Long id);
    Student updateStudent(Student student);
    List<Student> getAllStudents();
}
