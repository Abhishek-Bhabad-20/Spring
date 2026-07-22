package org.example;

import org.example.Config.MyConfig;
import org.example.beans.Student;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);
        Student student = context.getBean(Student.class);
        student.setStudentName("Abhishek");
        student.setRoll(20);
        System.out.println(student.toString());
    }
}
