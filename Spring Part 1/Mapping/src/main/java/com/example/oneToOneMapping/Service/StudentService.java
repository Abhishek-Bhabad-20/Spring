package com.example.oneToOneMapping.Service;

import com.example.oneToOneMapping.Entity.Course;
import com.example.oneToOneMapping.Entity.Student;
import com.example.oneToOneMapping.Repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepo;


    public void addStudent(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of couses");
        int noOfCouses = sc.nextInt();
        Student student = new Student("Abhi");
        for(int i = 0; i < noOfCouses; i++){
            System.out.println("Enter couse name");
            String tittle = sc.next();
            Course course = new Course(tittle);
            student.addCourse(course);
        }
        studentRepo.save(student);
    }
}
