# Smart Parking System

A console-based parking lot management system built with Java. Handles vehicle entry/exit, spot allocation, and fee calculation.

## Features

- Automatic spot allocation based on vehicle size (Motorcycle, Car, Bus)
- Check-in and check-out with timestamp tracking
- Fee calculation based on duration and vehicle type (10-min grace period)
- Real-time parking availability
- Ticket lookup by license plate
- Concurrency-safe with synchronized allocation

## Spot Compatibility

| Vehicle Type | Fits In |
|---|---|
| Motorcycle | Small, Medium, Large |
| Car | Medium, Large |
| Bus | Large only |

## Fee Rates

| Vehicle Type | Rate |
|---|---|
| Motorcycle | $1/hr |
| Car | $2/hr |
| Bus | $5/hr |

Parking under 10 minutes is free. Duration is rounded up to the next hour.

## Project Structure

```
src/main/java/com/smartparking/
├── entities/        - ParkingLot, Floor, ParkingSpot, Vehicle, ParkingTicket
├── enums/           - VehicleType, SpotSize, SpotStatus, TicketStatus
├── exception/       - Custom exceptions for validation and edge cases
├── repository/      - In-memory storage using ConcurrentHashMap
├── service/         - Business logic (allocation, fees, check-in/out)
└── SmartParkingApplication.java  - Main class with console menu
```

## How to Run

```bash
mvn clean package
java -jar target/smart-parking-1.0.0.jar
```

## Console Menu

```
1. Check-In
2. Check-Out
3. View Availability
4. Find Ticket by License Plate
5. Exit
```

## Requirements

- Java 17+
- Maven
