package com.example.AOPdemo1.service;

import org.aspectj.lang.ProceedingJoinPoint;
import org.springframework.stereotype.Service;

@Service
public class VehicleService implements VehicleRepo {
    @Override
    public void start() {
        System.out.println("Vehicle Service: starting....");
    }

    @Override
    public void stop(String msg) {
        System.out.println("Vehicle Service: stopping...."+msg);
    }

    @Override
    public void metrics(){
        System.out.println("Vehicle Service: fuel metrics...");
    }

    @Override
    public void problem()
    {
        // raise keyword
        // throw explicitly throw an error
        //EXCEPTION -- EXECPTION OBJECT -- NAME , DEFINATION , LOCATION -- STACK TRACE|
        throw new NullPointerException("there is some unknown issue with the vehicle");
    }
}
