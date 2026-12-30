package com.parking.model;

public class Truck extends Vehicle {
    public Truck(String licensePlate) {
        super(licensePlate);
    }

    @Override
    public VehicleType getType() {
        return VehicleType.TRUCK;
    }

    @Override
    public boolean canFit(Spot spot) {
        return spot.getSize() == SpotSize.LARGE;
    }
}