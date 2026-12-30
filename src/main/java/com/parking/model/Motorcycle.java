package com.parking.model;

public class Motorcycle extends Vehicle {
    public Motorcycle(String licensePlate) {
        super(licensePlate);
    }

    @Override
    public VehicleType getType() {
        return VehicleType.MOTORCYCLE;
    }

    @Override
    public boolean canFit(Spot spot) {
        return spot.getSize() == SpotSize.COMPACT
                || spot.getSize() == SpotSize.REGULAR
                || spot.getSize() == SpotSize.LARGE;
    }
}