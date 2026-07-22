package org.example.beans;

import org.springframework.stereotype.Component;

@Component
public class Batch {
    Batch(){
        System.out.println("My new Batch");
    }
    public String getBatch(){
        return "PDA-Batch-1";
    }

}
