package com.parking.model;

public abstract class Spot {
    private final String id;
    private final int floorNumber;
    private final SpotSize size;
    private final boolean reserved;
    private final boolean handicapped;
    private SpotStatus status;
    private Vehicle currentVehicle;

    protected Spot(String id, int floorNumber, SpotSize size, boolean reserved, boolean handicapped) {
        this.id = id;
        this.floorNumber = floorNumber;
        this.size = size;
        this.reserved = reserved;
        this.handicapped = handicapped;
        this.status = SpotStatus.FREE;
    }

    public String getId() {
        return id;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public SpotSize getSize() {
        return size;
    }

    public boolean isReserved() {
        return reserved;
    }

    public boolean isHandicapped() {
        return handicapped;
    }

    public SpotStatus getStatus() {
        return status;
    }

    public Vehicle getCurrentVehicle() {
        return currentVehicle;
    }

    public void occupy(Vehicle vehicle) {
        this.currentVehicle = vehicle;
        this.status = SpotStatus.OCCUPIED;
    }

    public void vacate() {
        this.currentVehicle = null;
        this.status = SpotStatus.FREE;
    }
}