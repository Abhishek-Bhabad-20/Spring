package org.example.beans;

import org.springframework.stereotype.Component;

@Component
public class Batch {
    private String BatchName;

    public String getBatchName() {
        return BatchName;
    }

    public void setBatchName(String batchName) {
        BatchName = batchName;
    }
}
