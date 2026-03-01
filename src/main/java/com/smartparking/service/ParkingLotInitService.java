package com.smartparking.service;

import com.smartparking.entities.Floor;
import com.smartparking.entities.ParkingLot;
import com.smartparking.entities.ParkingSpot;
import com.smartparking.enums.SpotSize;
import com.smartparking.repository.ParkingLotRepository;
import com.smartparking.repository.ParkingSpotRepository;

import java.util.Map;

public class ParkingLotInitService {

    private ParkingLotRepository lotRepo;
    private ParkingSpotRepository spotRepo;

    public ParkingLotInitService(ParkingLotRepository lotRepo, ParkingSpotRepository spotRepo) {
        this.lotRepo = lotRepo;
        this.spotRepo = spotRepo;
    }

    public ParkingLot initializeLot(String name, String address,
                                    Map<Integer, Map<SpotSize, Integer>> floorConfigs) {
        ParkingLot lot = new ParkingLot(name, address);

        for (Map.Entry<Integer, Map<SpotSize, Integer>> floorEntry : floorConfigs.entrySet()) {
            int floorNum = floorEntry.getKey();
            Floor floor = new Floor(floorNum);

            int spotNum = 1;
            for (Map.Entry<SpotSize, Integer> sizeEntry : floorEntry.getValue().entrySet()) {
                for (int i = 0; i < sizeEntry.getValue(); i++) {
                    ParkingSpot spot = new ParkingSpot(spotNum++, floor.getId(), floorNum, sizeEntry.getKey());
                    floor.addSpot(spot);
                    spotRepo.save(spot);
                }
            }
            lot.addFloor(floor);
        }

        lotRepo.save(lot);
        return lot;
    }
}
