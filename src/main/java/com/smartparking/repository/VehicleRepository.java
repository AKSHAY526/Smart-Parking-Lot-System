package com.smartparking.repository;

import com.smartparking.entities.Vehicle;

import java.util.concurrent.ConcurrentHashMap;

public class VehicleRepository {

    private ConcurrentHashMap<Integer, Vehicle> vehiclesById = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Vehicle> vehiclesByPlate = new ConcurrentHashMap<>();

    public Vehicle save(Vehicle vehicle) {
        vehiclesById.put(vehicle.getId(), vehicle);
        vehiclesByPlate.put(vehicle.getLicensePlate(), vehicle);
        return vehicle;
    }

    public Vehicle findById(int id) {
        return vehiclesById.get(id);
    }

    public Vehicle findByLicensePlate(String plate) {
        return vehiclesByPlate.get(plate);
    }
}
