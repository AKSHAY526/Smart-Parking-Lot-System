package com.smartparking.service;

import com.smartparking.entities.ParkingSpot;
import com.smartparking.enums.SpotSize;
import com.smartparking.enums.SpotStatus;
import com.smartparking.enums.VehicleType;
import com.smartparking.exception.NoAvailableSpotException;
import com.smartparking.repository.ParkingSpotRepository;

import java.util.Arrays;
import java.util.List;

public class SpotAllocationService {

    private ParkingSpotRepository spotRepo;

    public SpotAllocationService(ParkingSpotRepository spotRepo) {
        this.spotRepo = spotRepo;
    }

    // figure out which spot sizes work for this vehicle
    public List<SpotSize> getCompatibleSizes(VehicleType type) {
        switch (type) {
            case MOTORCYCLE: return Arrays.asList(SpotSize.SMALL, SpotSize.MEDIUM, SpotSize.LARGE);
            case CAR: return Arrays.asList(SpotSize.MEDIUM, SpotSize.LARGE);
            case BUS: return Arrays.asList(SpotSize.LARGE);
            default: throw new IllegalArgumentException("Unknown type: " + type);
        }
    }

    public synchronized ParkingSpot allocateSpot(VehicleType type) {
        List<SpotSize> sizes = getCompatibleSizes(type);
        List<ParkingSpot> available = spotRepo.findAvailableBySizes(sizes);

        if (available.isEmpty()) {
            throw new NoAvailableSpotException("No spot available for " + type);
        }

        // grab the first one (already sorted by floor, then spot number)
        ParkingSpot spot = available.get(0);
        spot.setStatus(SpotStatus.OCCUPIED);
        spotRepo.save(spot);
        return spot;
    }

    public synchronized void releaseSpot(int spotId) {
        ParkingSpot spot = spotRepo.findById(spotId);
        if (spot == null) throw new IllegalArgumentException("Spot not found: " + spotId);

        spot.setStatus(SpotStatus.AVAILABLE);
        spotRepo.save(spot);
    }
}
