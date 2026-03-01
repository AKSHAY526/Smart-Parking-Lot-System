package com.smartparking.entities;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {

    private static int counter = 0;

    private int id;
    private String name;
    private String address;
    private List<Floor> floors;

    public ParkingLot(String name, String address) {
        this.id = ++counter;
        this.name = name;
        this.address = address;
        this.floors = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public List<Floor> getFloors() { return floors; }

    public void addFloor(Floor floor) {
        floors.add(floor);
    }
}
