package com.smartparking.repository;

import com.smartparking.entities.ParkingLot;

import java.util.concurrent.ConcurrentHashMap;

public class ParkingLotRepository {

    private ConcurrentHashMap<Integer, ParkingLot> lots = new ConcurrentHashMap<>();

    public void save(ParkingLot lot) {
        lots.put(lot.getId(), lot);
    }

    public ParkingLot findById(int id) {
        return lots.get(id);
    }
}
