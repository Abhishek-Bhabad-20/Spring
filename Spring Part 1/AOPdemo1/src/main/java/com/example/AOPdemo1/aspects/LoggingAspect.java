package com.example.AOPdemo1.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.logging.Level;
import java.util.logging.Logger;

@Aspect // what logic will be executed
@Component
public class LoggingAspect {
    //SL4J
    Logger logger=Logger.getLogger(LoggingAspect.class.getName());// creating  log object and
    // giving to logmanager to handle
    // execution(modifier ? returntype package.class.method(argument) -- intercept method execution
    // before is advice when to implement
    // start method is pointcut -- which method request intercepted
    @Before("execution(* com.example.AOPdemo1.service.VehicleService.start() )")
    public void welcomeMsg(){
        //writing info level log
        logger.info("Thank you for Visiting us.");
    }
    @After("execution(* com.example.AOPdemo1.service.VehicleService.stop(..) )")
    // .. means any number of arguments
    public void sendMail(){
        //level of log
        // info general app information, warning -- warning message , severe -- serious failure
        // fine--detailed debugging , finer-- more detailed debugging , finest -- high detailed debugging by default they are hidden
        // config -- configuration details ,off - disable log , all enable all logging
        // severity order - severe, warning ,info ,fine , finer, finest
        logger.log(Level.SEVERE,"Vehicle needs service. Last 2 days for free service");
    }

    @Around("execution(* com.example.AOPdemo1.service.VehicleService.metrics() )")
    public void fuelMsg(ProceedingJoinPoint proceedingJoinPoint) throws Throwable
    {
        System.out.println("before method");
        Object result = proceedingJoinPoint.proceed(); // this executes actual methods
        // without proceed -- target method will not be executed
        System.out.println("after method");
    }

    @AfterThrowing("execution(* com.example.AOPdemo1.service.VehicleService.problem() )")
    public void errMsg()
    {
        logger.log(Level.SEVERE,"there is unexpected issue with your vehicle. please visit to near garage");
    }
    // 5 different types of advice
    // before, after, around= before + after
    //@AfterReturning after method return successfully
    //@AfterThrowing after method face exception
}
