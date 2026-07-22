package com.example.AOPdemo1.service;

import org.aspectj.lang.ProceedingJoinPoint;
import org.springframework.stereotype.Repository;


public interface VehicleRepo {

    public void start();
    public void stop(String msg);

    public void metrics();

    public void problem();
}
