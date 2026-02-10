package com.hugomera.swimlog.classes;

import com.hugomera.swimlog.classes.enums.PoolType;
import com.hugomera.swimlog.classes.enums.SwimmingTrainingTypes;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.UUID;

public class Athlete {
    private UUID id;
    private String name;
    private LocalDate birthDate;

    /*
    READ/WRITE TO TEXT FILE
     */
    public boolean readSwimmingSessionFromFile(String fileName) throws FileNotFoundException {
        File sessionFile = new File(fileName);
        String sessionString;
        String splitSessionString[];
        if(!sessionFile.exists()){
            System.out.println(fileName + " does not exist. Please try again with a valid file");
            return false;
        }
        Scanner input = new Scanner(sessionFile);
        while(input.hasNext()){
                sessionString = input.nextLine().trim();
                splitSessionString = sessionString.split(";");
                UUID id = UUID.fromString(splitSessionString[0]);
                LocalDate date = LocalDate.parse(splitSessionString[1]);
                int duration = Integer.parseInt(splitSessionString[2]);
                int effort = Integer.parseInt(splitSessionString[3]);
                String notes = splitSessionString[4];
                int totalDist = Integer.parseInt(splitSessionString[5]);
                int effectiveDist = Integer.parseInt(splitSessionString[6]);
                SwimmingTrainingTypes swimType = SwimmingTrainingTypes.valueOf(splitSessionString[7]);
                PoolType pool = PoolType.valueOf(splitSessionString[8]);
                TrainingSession session = new SwimmingSession(id, date, duration, effort, notes, totalDist, effectiveDist, swimType, pool);
        }
        return true;
    }

    /*
    SETTERS AND GETTERS
    */
    public void setId(UUID id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setBirthDate(LocalDate birthDate){
        this.birthDate = birthDate;
    }
    public UUID getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
    public LocalDate getBirthDate(){
        return this.birthDate;
    }

    /*
    CONSTRUCTORS
     */
    public Athlete(){}
    public Athlete(UUID id, String name, LocalDate birthDate){
        this.id=id;
        this.name=name;
        this.birthDate=birthDate;
    }

    /*
    TO STRING OVERRIDE
    FORMAT: UUID;NAME;BIRTHDATE
    */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(id.toString());
        sb.append(";");
        sb.append(name);
        sb.append(";");
        sb.append(birthDate.toString());

        return (sb.toString());
    }

}
