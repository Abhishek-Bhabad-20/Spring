package org.example;

import org.example.beans.Batch;
import org.example.beans.Student;
import org.example.config.MyConfig;
import org.example.config.NewConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        //creating spring container
        //telling spring to MyConfig.class use as config source
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class, NewConfig.class);

        //getBean() - return an beam obj
        Student student = context.getBean("OldStudent",Student.class);
        System.out.println(student.getStudentName());
        System.out.println(student.getRoll());
        System.out.println(student.toString());
        System.out.println();


        Student student1 = context.getBean("NewStudent",Student.class);
        System.out.println(student1.getStudentName());
        System.out.println(student1.getRoll());
        System.out.println(student1.toString());
        System.out.println();

        System.out.println("=======primary(as default)============");
        Student student2 = context.getBean(Student.class);
        System.out.println(student2.getStudentName());
        System.out.println(student2.getRoll());
        System.out.println(student2.toString());
        System.out.println();


        Batch batch = context.getBean("batch",Batch.class);
        System.out.println("====new config====");
        System.out.println(batch.toString());

    }
}
