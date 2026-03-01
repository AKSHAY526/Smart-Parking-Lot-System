package com.smartparking.service;

import com.smartparking.enums.VehicleType;

import java.time.Duration;
import java.time.LocalDateTime;

public class FeeCalculationService {

    private static final int GRACE_PERIOD_MINUTES = 10;

    public double getHourlyRate(VehicleType type) {
        switch (type) {
            case MOTORCYCLE: return 1.0;
            case CAR: return 2.0;
            case BUS: return 5.0;
            default: return 0;
        }
    }

    public double calculateFee(VehicleType type, LocalDateTime entry, LocalDateTime exit) {
        long mins = Duration.between(entry, exit).toMinutes();

        // free if under grace period
        if (mins <= GRACE_PERIOD_MINUTES) return 0;

        long hours = (long) Math.ceil(mins / 60.0);
        return getHourlyRate(type) * hours;
    }
}
