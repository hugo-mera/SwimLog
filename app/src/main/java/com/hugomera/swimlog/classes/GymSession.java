package com.hugomera.swimlog.classes;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class GymSession extends TrainingSession{

    private List<GymExercises> exercises;

    /*
    CONSTRUCTOR
     */
    public GymSession(UUID id, LocalDate date, int durationMinutes, int perceivedEffort, String notes){
        super(id, date, durationMinutes, perceivedEffort, notes);
    }

}
