package com.example.AOPdemo1.beans;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Getter @Setter
@Component
public class Vehicle {

    private String vehicleName;

    public void start()
    {
        System.out.println("Vehicle is started");
    }

    public void stop(String msg)
    {
        System.out.println("Vehicle is stopped"+msg);
    }


}
