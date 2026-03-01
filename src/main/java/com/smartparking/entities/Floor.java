package com.smartparking.entities;

import java.util.ArrayList;
import java.util.List;

public class Floor {

    private static int counter = 0;

    private int id;
    private int floorNumber;
    private List<ParkingSpot> spots;

    public Floor(int floorNumber) {
        this.id = ++counter;
        this.floorNumber = floorNumber;
        this.spots = new ArrayList<>();
    }

    public int getId() { return id; }
    public int getFloorNumber() { return floorNumber; }
    public List<ParkingSpot> getSpots() { return spots; }

    public void addSpot(ParkingSpot spot) {
        spots.add(spot);
    }
}
