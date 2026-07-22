package com.example.student.services;

import com.example.student.entity.Student;
import com.example.student.exception.StudentException;
import com.example.student.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService implements StudentServiceInterface {

    @Autowired
    StudentRepo studentRepo;

    @Override
    public Student addStudent(Student student) {
        Student student1 = studentRepo.save(student);
        return student1;
    }

    @Override
    public Student searchStudentOnBasisId(Long id) {
        return studentRepo.findById(id).orElseThrow(() -> new StudentException(id));
    }

    @Override
    public Student deleteStudentById(Long id) {
        Student student = studentRepo.findById(id).orElseThrow(() -> new StudentException(id));
        studentRepo.deleteById(id);
        student.setStatus("Student is removed");
        return student;
    }

    @Override
    public Student updateStudent(Student student) {
        Student student1 = studentRepo.findById(student.getId()).orElseThrow(() -> new StudentException("failed to update"));
        student1.setName(student.getName());
        student1.setEmail(student.getEmail());
        student1.setCourse(student.getCourse());
        Student updatedStudent = studentRepo.save(student1);
        return updatedStudent;
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }
}
