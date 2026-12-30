package com.parking.model;
public class ParkingSpot extends Spot {
    public ParkingSpot(String id, int floorNumber, SpotSize size, boolean reserved, boolean handicapped) {
        super(id, floorNumber, size, reserved, handicapped);
    }
}