package com.smartcampus.model;

public class Sensor {

    private int id;

    private String type;

    private String location;

    private int roomId;

    // ⭐ REQUIRED FIELD
    private String status;

    // ⭐ REQUIRED FIELD
    private double currentValue;


    // ==============================
    // CONSTRUCTORS
    // ==============================

    public Sensor() {

    }

    public Sensor(
            int id,
            String type,
            String location,
            int roomId,
            String status) {

        this.id = id;
        this.type = type;
        this.location = location;
        this.roomId = roomId;
        this.status = status;
    }


    // ==============================
    // GETTERS & SETTERS
    // ==============================

    public int getId() {

        return id;
    }

    public void setId(int id) {

        this.id = id;
    }


    public String getType() {

        return type;
    }

    public void setType(String type) {

        this.type = type;
    }


    public String getLocation() {

        return location;
    }

    public void setLocation(String location) {

        this.location = location;
    }


    public int getRoomId() {

        return roomId;
    }

    public void setRoomId(int roomId) {

        this.roomId = roomId;
    }


    // ⭐ STATUS

    public String getStatus() {

        return status;
    }

    public void setStatus(String status) {

        this.status = status;
    }


    // ⭐ CURRENT VALUE

    public double getCurrentValue() {

        return currentValue;
    }

    public void setCurrentValue(
            double currentValue) {

        this.currentValue = currentValue;
    }

}