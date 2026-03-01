package com.smartparking.repository;

import com.smartparking.entities.ParkingSpot;
import com.smartparking.enums.SpotSize;
import com.smartparking.enums.SpotStatus;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class ParkingSpotRepository {

    private ConcurrentHashMap<Integer, ParkingSpot> spots = new ConcurrentHashMap<>();

    public void save(ParkingSpot spot) {
        spots.put(spot.getId(), spot);
    }

    public ParkingSpot findById(int id) {
        return spots.get(id);
    }

    public List<ParkingSpot> findAvailableBySizes(List<SpotSize> sizes) {
        return spots.values().stream()
                .filter(s -> s.getStatus() == SpotStatus.AVAILABLE)
                .filter(s -> sizes.contains(s.getSize()))
                .sorted(Comparator.comparingInt(ParkingSpot::getFloorNumber)
                        .thenComparingInt(ParkingSpot::getSpotNumber))
                .collect(Collectors.toList());
    }

    public long countBySize(SpotSize size) {
        return spots.values().stream()
                .filter(s -> s.getStatus() == SpotStatus.AVAILABLE && s.getSize() == size)
                .count();
    }
}
