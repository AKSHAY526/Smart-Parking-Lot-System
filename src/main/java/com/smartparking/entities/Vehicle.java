package com.smartparking.entities;

import com.smartparking.enums.VehicleType;

public class Vehicle {

    private static int counter = 0;

    private int id;
    private String licensePlate;
    private VehicleType type;

    public Vehicle(String licensePlate, VehicleType type) {
        this.id = ++counter;
        this.licensePlate = licensePlate;
        this.type = type;
    }

    public int getId() { return id; }
    public String getLicensePlate() { return licensePlate; }
    public VehicleType getType() { return type; }
}
