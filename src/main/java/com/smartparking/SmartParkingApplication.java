package com.smartparking;

import com.smartparking.entities.ParkingSpot;
import com.smartparking.entities.ParkingTicket;
import com.smartparking.enums.SpotSize;
import com.smartparking.enums.VehicleType;
import com.smartparking.repository.ParkingLotRepository;
import com.smartparking.repository.ParkingSpotRepository;
import com.smartparking.repository.ParkingTicketRepository;
import com.smartparking.repository.VehicleRepository;
import com.smartparking.service.FeeCalculationService;
import com.smartparking.service.ParkingLotInitService;
import com.smartparking.service.ParkingLotService;
import com.smartparking.service.SpotAllocationService;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class SmartParkingApplication {

    public static void main(String[] args) {

        // setup repos
        ParkingLotRepository lotRepo = new ParkingLotRepository();
        ParkingSpotRepository spotRepo = new ParkingSpotRepository();
        ParkingTicketRepository ticketRepo = new ParkingTicketRepository();
        VehicleRepository vehicleRepo = new VehicleRepository();

        // setup services
        FeeCalculationService feeService = new FeeCalculationService();
        SpotAllocationService allocationService = new SpotAllocationService(spotRepo);
        ParkingLotInitService initService = new ParkingLotInitService(lotRepo, spotRepo);
        ParkingLotService lotService = new ParkingLotService(
                vehicleRepo, ticketRepo, allocationService, feeService, spotRepo);

        // init lot with 2 floors
        Map<Integer, Map<SpotSize, Integer>> config = new LinkedHashMap<>();

        Map<SpotSize, Integer> f1 = new LinkedHashMap<>();
        f1.put(SpotSize.SMALL, 5);
        f1.put(SpotSize.MEDIUM, 5);
        f1.put(SpotSize.LARGE, 3);
        config.put(1, f1);

        Map<SpotSize, Integer> f2 = new LinkedHashMap<>();
        f2.put(SpotSize.SMALL, 5);
        f2.put(SpotSize.MEDIUM, 5);
        f2.put(SpotSize.LARGE, 2);
        config.put(2, f2);

        initService.initializeLot("City Center Parking", "123 Main St", config);

        System.out.println("=== Smart Parking System ===");
        System.out.println("Lot ready. Availability: " + lotService.getAvailability());

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n1. Check-In");
            System.out.println("2. Check-Out");
            System.out.println("3. View Availability");
            System.out.println("4. Find Ticket by License Plate");
            System.out.println("5. Exit");
            System.out.print("> ");

            String input = sc.nextLine().trim();

            try {
                switch (input) {
                    case "1":
                        System.out.print("License plate: ");
                        String plate = sc.nextLine().trim();

                        System.out.println("Vehicle type: 1-Motorcycle  2-Car  3-Bus");
                        System.out.print("> ");
                        String vt = sc.nextLine().trim();

                        VehicleType type;
                        if (vt.equals("1")) type = VehicleType.MOTORCYCLE;
                        else if (vt.equals("2")) type = VehicleType.CAR;
                        else if (vt.equals("3")) type = VehicleType.BUS;
                        else { System.out.println("Invalid type."); continue; }

                        ParkingTicket t = lotService.checkIn(plate, type);
                        ParkingSpot spot = lotService.getSpotDetails(t.getSpotId());
                        System.out.println("Checked in. Ticket #" + t.getId()
                                + " | Floor " + spot.getFloorNumber()
                                + ", Spot " + spot.getSpotNumber()
                                + " (" + spot.getSize() + ")"
                                + " | " + t.getEntryTime());
                        break;

                    case "2":
                        System.out.print("Ticket #: ");
                        int ticketId = Integer.parseInt(sc.nextLine().trim());

                        ParkingTicket done = lotService.checkOut(ticketId);
                        System.out.println("Checked out. Fee: $" + done.getFee()
                                + " | In: " + done.getEntryTime()
                                + " | Out: " + done.getExitTime());
                        break;

                    case "3":
                        System.out.println("Available spots:");
                        lotService.getAvailability().forEach((size, count) ->
                                System.out.println("  " + size + ": " + count));
                        break;

                    case "4":
                        System.out.print("License plate: ");
                        String searchPlate = sc.nextLine().trim();
                        ParkingTicket found = lotService.findActiveTicket(searchPlate);
                        if (found == null) {
                            System.out.println("No active ticket for " + searchPlate);
                        } else {
                            ParkingSpot s = lotService.getSpotDetails(found.getSpotId());
                            System.out.println("Ticket #" + found.getId()
                                    + " | Floor " + s.getFloorNumber()
                                    + ", Spot " + s.getSpotNumber()
                                    + " | Parked since: " + found.getEntryTime());
                        }
                        break;

                    case "5":
                        running = false;
                        System.out.println("Bye.");
                        break;

                    default:
                        System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
    }
}
