package org.example.config;

import org.example.beans.Batch;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NewConfig {

    @Bean(name="batch")
    Batch getBatch(){
        Batch b = new Batch();
        b.setBatchName("PDA-1");
        b.setBatchStrength(26);
        return b;
    }

}
