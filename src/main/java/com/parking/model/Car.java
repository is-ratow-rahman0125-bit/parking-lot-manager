package com.parking.model;

public class Car extends Vehicle {
    public Car(String licensePlate) {
        super(licensePlate);
    }

    @Override
    public VehicleType getType() {
        return VehicleType.CAR;
    }

    @Override
    public boolean canFit(Spot spot) {
        return spot.getSize() == SpotSize.REGULAR
                || spot.getSize() == SpotSize.LARGE;
    }
}