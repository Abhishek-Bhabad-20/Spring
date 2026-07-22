package org.example.config;


import org.example.beans.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

//class is declare as configuration
@Configuration
@Import(NewConfig.class) //way 2
public class MyConfig {
    //@Bean indicates to Spring Container that method to produce object mange my Storing container
    @Bean(name="OldStudent")
    Student getStudent(){
        Student s = new Student();
        s.setStudentName("Abhishek");
        s.setRoll(20);
        return s;
    }

    @Bean(name="NewStudent")
    Student getStudent1(){
        Student s = new Student();
        s.setStudentName("Akash");
        s.setRoll(12);
        return s;
    }

    @Bean
    @Primary //by default
    Student getStudent2(){
        Student s = new Student();
        s.setStudentName("Sarvesh");
        s.setRoll(8);
        return s;
    }


}
