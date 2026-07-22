package org.example.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Feedback {
    private int Avgfeedback;
    private Trainer trainer;

    public int getAvgfeedback() {
        return Avgfeedback;
    }

    public void setAvgfeedback(int avgfeedback) {
        Avgfeedback = avgfeedback;
    }

    @Autowired
    public Feedback(Trainer trainer) {
        this.trainer = trainer;
    }

    @Override
    public String toString() {
        return "Feedback{" +
                "Avgfeedback=" + Avgfeedback +
                ", trainer="  + trainer.getTrainerName() +", "+ trainer.getTrainerId() +
                '}';
    }
}
