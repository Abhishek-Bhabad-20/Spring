package org.example.beans;

public class Batch {
    private String BatchName;
    private int BatchStrength;

    public String getBatchName() {
        return BatchName;
    }

    public void setBatchName(String batchName) {
        BatchName = batchName;
    }

    public int getBatchStrength() {
        return BatchStrength;
    }

    public void setBatchStrength(int batchStrength) {
        BatchStrength = batchStrength;
    }

    @Override
    public String toString() {
        return "Batch{" +
                "BatchName='" + BatchName + '\'' +
                ", BatchStrength=" + BatchStrength +
                '}';
    }
}
