package com.parking.model;
import java.util.List;

public class Floor<S extends Spot> {
    private final int number;
    private final List<S> spots;

    public Floor(int number, List<S> spots) {
        this.number = number;
        this.spots = List.copyOf(spots);
    }

    public int getNumber() { return number; }
    public List<S> getSpots() { return spots; }
}