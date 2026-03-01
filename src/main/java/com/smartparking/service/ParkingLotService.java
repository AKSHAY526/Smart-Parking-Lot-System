package com.smartparking.service;

import com.smartparking.entities.ParkingSpot;
import com.smartparking.entities.ParkingTicket;
import com.smartparking.entities.Vehicle;
import com.smartparking.enums.SpotSize;
import com.smartparking.enums.TicketStatus;
import com.smartparking.enums.VehicleType;
import com.smartparking.exception.DuplicateCheckInException;
import com.smartparking.exception.InvalidTicketException;
import com.smartparking.exception.InvalidVehicleException;
import com.smartparking.repository.ParkingSpotRepository;
import com.smartparking.repository.ParkingTicketRepository;
import com.smartparking.repository.VehicleRepository;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

public class ParkingLotService {

    private VehicleRepository vehicleRepo;
    private ParkingTicketRepository ticketRepo;
    private SpotAllocationService allocationService;
    private FeeCalculationService feeService;
    private ParkingSpotRepository spotRepo;

    public ParkingLotService(VehicleRepository vehicleRepo, ParkingTicketRepository ticketRepo,
                             SpotAllocationService allocationService, FeeCalculationService feeService,
                             ParkingSpotRepository spotRepo) {
        this.vehicleRepo = vehicleRepo;
        this.ticketRepo = ticketRepo;
        this.allocationService = allocationService;
        this.feeService = feeService;
        this.spotRepo = spotRepo;
    }

    public ParkingTicket checkIn(String licensePlate, VehicleType vehicleType) {
        if (licensePlate == null || licensePlate.trim().isEmpty())
            throw new InvalidVehicleException("License plate cannot be empty");
        if (vehicleType == null)
            throw new InvalidVehicleException("Vehicle type is required");

        // check if this vehicle is already parked
        Vehicle existing = vehicleRepo.findByLicensePlate(licensePlate);
        if (existing != null && ticketRepo.findActiveByVehicleId(existing.getId()) != null) {
            throw new DuplicateCheckInException("Vehicle " + licensePlate + " is already checked in");
        }

        Vehicle vehicle = existing != null ? existing : vehicleRepo.save(new Vehicle(licensePlate, vehicleType));
        ParkingSpot spot = allocationService.allocateSpot(vehicleType);

        ParkingTicket ticket = new ParkingTicket(vehicle.getId(), spot.getId());
        return ticketRepo.save(ticket);
    }

    public ParkingTicket checkOut(int ticketId) {
        ParkingTicket ticket = ticketRepo.findById(ticketId);
        if (ticket == null)
            throw new InvalidTicketException("Ticket not found: " + ticketId);
        if (ticket.getStatus() != TicketStatus.ACTIVE)
            throw new InvalidTicketException("Ticket already completed: " + ticketId);

        ticket.setExitTime(LocalDateTime.now());

        Vehicle vehicle = vehicleRepo.findById(ticket.getVehicleId());
        double fee = feeService.calculateFee(vehicle.getType(), ticket.getEntryTime(), ticket.getExitTime());
        ticket.setFee(fee);
        ticket.setStatus(TicketStatus.COMPLETED);

        allocationService.releaseSpot(ticket.getSpotId());
        return ticketRepo.save(ticket);
    }

    // lookup active ticket by license plate
    public ParkingTicket findActiveTicket(String licensePlate) {
        Vehicle vehicle = vehicleRepo.findByLicensePlate(licensePlate);
        if (vehicle == null) return null;
        return ticketRepo.findActiveByVehicleId(vehicle.getId());
    }

    public ParkingSpot getSpotDetails(int spotId) {
        return spotRepo.findById(spotId);
    }

    public Map<SpotSize, Long> getAvailability() {
        Map<SpotSize, Long> result = new LinkedHashMap<>();
        for (SpotSize size : SpotSize.values()) {
            result.put(size, spotRepo.countBySize(size));
        }
        return result;
    }

}
