package org.example;

import org.example.Config.MyConfig;
import org.example.beans.Batch;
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
        Batch batch = context.getBean(Batch.class);
        student.setStudentName("Abhi");
        student.setRoll(20);
        batch.setBatchName("PDA");
        System.out.println(student.toString());

    }
}
