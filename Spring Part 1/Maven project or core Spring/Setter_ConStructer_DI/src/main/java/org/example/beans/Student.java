package org.example.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
    private String StudentName;
    private int roll;
    private Batch batch;

    public String getStudentName() {
        return StudentName;
    }

    public void setStudentName(String studentName) {
        StudentName = studentName;
    }

    public int getRoll() {
        return roll;
    }

    public void setRoll(int roll) {
        this.roll = roll;
    }

    public Batch getBatch() {
        return batch;
    }

    //setter DI
    @Autowired
    public void setBatch(Batch batch) {
        this.batch = batch;


    }

    @Override
    public String toString() {
        return "Student{" +
                "StudentName='" + StudentName + '\'' +
                ", roll=" + roll +
                ", batch="  +batch.getBatchName() +
                '}';
    }
}
