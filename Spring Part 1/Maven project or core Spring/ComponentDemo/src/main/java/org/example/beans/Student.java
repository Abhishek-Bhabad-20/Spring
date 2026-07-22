package org.example.beans;

import org.springframework.stereotype.Component;

@Component  //tell spring to make it an object automatically
public class Student {
    private String StudentName;
    private int Roll;

    public String getStudentName() {
        return StudentName;
    }

    public void setStudentName(String studentName) {
        StudentName = studentName;
    }

    public int getRoll() {
        return Roll;
    }

    public void setRoll(int roll) {
        Roll = roll;
    }

    @Override
    public String toString() {
        return "Student{" +
                "StudentName='" + StudentName + '\'' +
                ", Roll=" + Roll +
                '}';
    }
}
