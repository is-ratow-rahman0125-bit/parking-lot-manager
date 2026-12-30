package com.parking.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
    private final String id = UUID.randomUUID().toString().substring(0, 8);
    private final Vehicle vehicle;
    private final Spot spot;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double fee;

    public Ticket(Vehicle vehicle, Spot spot, LocalDateTime entryTime) {
        this.vehicle = vehicle;
        this.spot = spot;
        this.entryTime = entryTime;
    }

    public String getId() { return id; }
    public Vehicle getVehicle() { return vehicle; }
    public Spot getSpot() { return spot; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime() { return exitTime; }
    public double getFee() { return fee; }

    public void close(LocalDateTime time) { this.exitTime = time; }
    public void setFee(double fee) { this.fee = fee; }
}