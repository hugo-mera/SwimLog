package com.hugomera.swimlog.classes;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public abstract class TrainingSession {
    private UUID id;
    private LocalDate date;
    private int durationMinutes;
    private int perceivedEffort; //RPE 1-10
    private String notes;

    /*
    GETTERS
     */
    public UUID getId() {
        return id;
    }
    public LocalDate getDate() {
        return date;
    }
    public int getDurationMinutes() {
        return durationMinutes;
    }
    public int getPerceivedEffort() {
        return perceivedEffort;
    }
    public String getNotes() {
        return notes;
    }

    /*
    SETTERS
     */
    public void setId(UUID id) {
        this.id = id;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }
    public void setPerceivedEffort(int perceivedEffort) {
        this.perceivedEffort = perceivedEffort;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }

    /*
    CONSTRUCTORS
     */
    public  TrainingSession(){}
    public TrainingSession(UUID id, LocalDate date, int durationMinutes, int perceivedEffort, String notes){
        this.id=id;
        this.date=date;
        this.durationMinutes=durationMinutes;
        this.perceivedEffort=perceivedEffort;
        this.notes=notes;
    }

    /*
    TO STRING OVERRIDE
    FORMAT: ID;DATE;DURATION;EFFORT;NOTES
     */
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append(id.toString());
        sb.append(";");
        sb.append(durationMinutes);
        sb.append(";");
        sb.append(perceivedEffort);
        sb.append(";");
        sb.append(notes);

        return sb.toString();

        //TODO: will not be able to read the notes if we wanna use text files line per line.Tr
    }
}
