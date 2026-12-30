package com.parking.service;

import com.parking.model.*;
import com.parking.policy.*;

import java.time.Duration;
import java.time.LocalDate;
import java.util.*;

public class ParkingService {
    private final Lot<ParkingSpot> lot;
    private final Map<VehicleType, FeePolicy> rules = new EnumMap<>(VehicleType.class);
    private final List<Ticket> completed = new ArrayList<>();

    public ParkingService(Lot<ParkingSpot> lot) {
        this.lot = lot;
        // Fee rules by vehicle type (amounts in GHS)
        rules.put(VehicleType.MOTORCYCLE, new FlatRateFeePolicy(3));
        rules.put(VehicleType.CAR, new HourlyFeePolicy(5));
        // A rule written as a lambda: base charge plus a rate per started hour
        rules.put(VehicleType.TRUCK,
                d -> 10 + 8 * Math.max(1, Math.ceil(d.toMinutes() / 60.0)));
    }

    public Lot<ParkingSpot> getLot() { return lot; }

    // An empty result means the lot is full for this vehicle
    public Optional<Ticket> park(Vehicle vehicle, boolean handicappedPermit) {
        return lot.enter(vehicle, handicappedPermit);
    }

    public Optional<Ticket> leave(String ticketId) {
        Optional<Ticket> result = lot.exit(ticketId);
        result.ifPresent(t -> {
            Duration stay = Duration.between(t.getEntryTime(), t.getExitTime());
            t.setFee(rules.get(t.getVehicle().getType()).calculate(stay));
            completed.add(t);
        });
        return result;
    }

    public double dailyRevenue(LocalDate date) {
        return completed.stream()
                .filter(t -> t.getExitTime().toLocalDate().equals(date))
                .map(Ticket::getFee)
                .reduce(0.0, Double::sum);
    }
}