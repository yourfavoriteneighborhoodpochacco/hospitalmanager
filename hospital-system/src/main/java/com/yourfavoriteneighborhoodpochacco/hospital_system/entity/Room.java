package com.yourfavoriteneighborhoodpochacco.hospital_system.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roomNumber;
    private String type;
    private boolean occupied;

    private Long patientId;
    private int capacity;
    private String department;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId(){
        return id;
    }

    public void setRoomNumber(String roomNumber){
        this.roomNumber = roomNumber;
    }

    public String getRoomNumber(){
        return roomNumber;
    }

    public void setType(String type){
        this.type = type;
    }

    public String getType(){
        return type;
    }

    public void setOccupancy(boolean occupied){
        this.occupied = occupied;
    }

    public boolean getOccupancy(){
        return occupied;
    }

    public void setPatientId(Long patientId){
        this.patientId = patientId;
    }

    public Long getPatientId(){
        return patientId;
    }

    public void setCapacity(int capacity){
        this.capacity = capacity;
    }

    public int getCapacity(){
        return capacity;
    }

    public void setDepartment(String department){
        this.department = department;
    }

    public String getDepartment(){
        return department;
    }
}