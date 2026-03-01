package com.smartparking.entities;

import com.smartparking.enums.TicketStatus;

import java.time.LocalDateTime;

public class ParkingTicket {

    private static int counter = 0;

    private int id;
    private int vehicleId;
    private int spotId;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double fee;
    private TicketStatus status;

    public ParkingTicket(int vehicleId, int spotId) {
        this.id = ++counter;
        this.vehicleId = vehicleId;
        this.spotId = spotId;
        this.entryTime = LocalDateTime.now();
        this.status = TicketStatus.ACTIVE;
    }

    public int getId() { return id; }
    public int getVehicleId() { return vehicleId; }
    public int getSpotId() { return spotId; }

    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime() { return exitTime; }
    public void setExitTime(LocalDateTime exitTime) { this.exitTime = exitTime; }

    public double getFee() { return fee; }
    public void setFee(double fee) { this.fee = fee; }

    public TicketStatus getStatus() { return status; }
    public void setStatus(TicketStatus status) { this.status = status; }
}
