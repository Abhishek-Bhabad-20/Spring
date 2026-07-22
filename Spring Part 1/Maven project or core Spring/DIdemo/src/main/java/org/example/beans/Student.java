package org.example.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
    private String StudetName;
    private int Roll;

    //feid injection
    @Autowired
    private Batch batch;

    Student(){
        System.out.println("Hello Batch");
    }

    public String getStudetName() {
        return StudetName;
    }

    public void setStudetName(String studetName) {
        StudetName = studetName;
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
                "StudetName='" + StudetName + '\'' +
                ", Roll=" + Roll +
                '}'+ '\n' + batch.getBatch();
    }
}
