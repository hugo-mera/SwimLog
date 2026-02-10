package com.hugomera.swimlog.classes;

import java.util.List;

public class GymExercises {
    private String name;
    private int sets;
    private int reps;
    private float[] loadKg;

    /*
    GETTERS
    */
    public String getName() {
        return name;
    }
    public int getSets() {
        return sets;
    }
    public int getReps() {
        return reps;
    }
    public float[] getLoadKg() {
        return loadKg;
    }

    /*
    SETTERS
    */

    public void setName(String name) {
        this.name = name;
    }
    public void setSets(int sets) {
        this.sets = sets;
    }
    public void setReps(int reps) {
        this.reps = reps;
    }
    public void setLoadKg(float[] loadKg) {
        this.loadKg = loadKg;
    }

    /*
    CONSTRUCTORS
    */
    public GymExercises(){}
    public GymExercises(String name, int sets, int reps, float[] loadKg){
        this.name = name;
        this.sets = sets;
        this.reps = reps;
        this.loadKg = loadKg;
    }

    /*
    TO STRING OVERRIDE (format: name;sets:reps;loadKg[0];loadKg[1];...;loadKg[sets-1];
     */
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append(name);
        sb.append(";");
        sb.append(sets);
        sb.append(";");
        sb.append(reps);
        sb.append(";");
        for (int i = 0; i<sets-1; i++){
            sb.append(loadKg[0]);
            sb.append(";");
        }
        return sb.toString();
    }
}
