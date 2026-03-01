package com.smartparking.entities;

import com.smartparking.enums.SpotSize;
import com.smartparking.enums.SpotStatus;

public class ParkingSpot {

    private static int counter = 0;

    private int id;
    private int spotNumber;
    private int floorId;
    private int floorNumber;
    private SpotSize size;
    private SpotStatus status;

    public ParkingSpot(int spotNumber, int floorId, int floorNumber, SpotSize size) {
        this.id = ++counter;
        this.spotNumber = spotNumber;
        this.floorId = floorId;
        this.floorNumber = floorNumber;
        this.size = size;
        this.status = SpotStatus.AVAILABLE;
    }

    public int getId() { return id; }
    public int getSpotNumber() { return spotNumber; }
    public int getFloorId() { return floorId; }
    public int getFloorNumber() { return floorNumber; }
    public SpotSize getSize() { return size; }

    public SpotStatus getStatus() { return status; }
    public void setStatus(SpotStatus status) { this.status = status; }
}
