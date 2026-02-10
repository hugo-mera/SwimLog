package com.hugomera.swimlog.classes;

import com.hugomera.swimlog.classes.enums.PoolType;
import com.hugomera.swimlog.classes.enums.SwimmingTrainingTypes;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.util.UUID;

public class SwimmingSession extends TrainingSession {
    private int totalDistanceMeters;
    private int totalEffectiveMeters;
    private SwimmingTrainingTypes trainingTypes;
    private PoolType poolType;

    /*
    GETTERS
     */
    public int getTotalDistanceMeters(){
        return this.totalDistanceMeters;
    }
    public int getTotalEffectiveMeters(){
        return this.totalEffectiveMeters;
    }
    public SwimmingTrainingTypes getTrainingTypes(){
        return this.trainingTypes;
    }
    public PoolType getPoolType(){
        return this.poolType;
    }

    /*
    SETTERS
     */
    public void setTotalDistanceMeters(int totalDistanceMeters){
        this.totalDistanceMeters=totalDistanceMeters;
    }
    public void setTotalEffectiveMeters(int totalEffectiveMeters){
        this.totalEffectiveMeters = totalEffectiveMeters;
    }
    public void setTrainingTypes(SwimmingTrainingTypes trainingTypes){
        this.trainingTypes = trainingTypes;
    }
    public void setPoolType(PoolType poolType){
        this.poolType = poolType;
    }



    /*
    CONSTRUCTORS
     */
    public SwimmingSession(){}
    public SwimmingSession(UUID id, LocalDate date, int durationMinutes, int perceivedEffort, String notes, int totalDistanceMeters, int totalEffectiveMeters, SwimmingTrainingTypes trainingTypes, PoolType poolType){
        super(id, date, durationMinutes, perceivedEffort, notes);
        this.totalDistanceMeters = totalDistanceMeters;
        this.totalEffectiveMeters = totalEffectiveMeters;
        this.trainingTypes = trainingTypes;
        this.poolType = poolType;
    }

    /*
    TO STRING OVERRIDE:
    FORMAT: SUPER;DISTANCE;EFFECTIVE;TRAINING-TYPE;POOL-TYPE
     */
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(";");
        sb.append(totalDistanceMeters);
        sb.append(";");
        sb.append(totalEffectiveMeters);
        sb.append(";");
        sb.append(trainingTypes.toString());
        sb.append(";");
        sb.append(poolType.toString());

        return sb.toString();
    }
}
