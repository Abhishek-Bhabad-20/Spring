package org.example;

import org.example.beans.Feedback;
import org.example.beans.Trainer;
import org.example.config.MyConfig;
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
        Feedback feedback=  context.getBean(Feedback.class);
        Trainer trainer =  context.getBean(Trainer.class);
        trainer.setTrainerName("Sarvesh");
        trainer.setTrainerId(1);
        feedback.setAvgfeedback(70);
        System.out.println(feedback.toString());


    }
}
