package com.smartparking.repository;

import com.smartparking.entities.ParkingTicket;
import com.smartparking.enums.TicketStatus;

import java.util.concurrent.ConcurrentHashMap;

public class ParkingTicketRepository {

    private ConcurrentHashMap<Integer, ParkingTicket> tickets = new ConcurrentHashMap<>();

    public ParkingTicket save(ParkingTicket ticket) {
        tickets.put(ticket.getId(), ticket);
        return ticket;
    }

    public ParkingTicket findById(int id) {
        return tickets.get(id);
    }

    public ParkingTicket findActiveByVehicleId(int vehicleId) {
        return tickets.values().stream()
                .filter(t -> t.getVehicleId() == vehicleId && t.getStatus() == TicketStatus.ACTIVE)
                .findFirst()
                .orElse(null);
    }
}
