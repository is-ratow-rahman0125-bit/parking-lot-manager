package com.parking.model;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class Lot<S extends Spot> {
    private final List<Floor<S>> floors;
    private final Map<String, Ticket> activeTickets = new HashMap<>();

    public Lot(List<Floor<S>> floors) {
        this.floors = List.copyOf(floors);
    }

    public List<Floor<S>> getFloors() { return floors; }

    // An empty result means no suitable spot (lot full)
    public Optional<Ticket> enter(Vehicle vehicle, boolean handicappedPermit) {
        Optional<S> free = floors.stream()
                .flatMap(f -> f.getSpots().stream())
                .filter(s -> s.getStatus() == SpotStatus.FREE)
                .filter(s -> !s.isReserved())
                .filter(s -> handicappedPermit || !s.isHandicapped())
                .filter(vehicle::canFit)
                .findFirst();

        return free.map(spot -> {
            spot.occupy(vehicle);
            Ticket ticket = new Ticket(vehicle, spot, LocalDateTime.now());
            activeTickets.put(ticket.getId(), ticket);
            return ticket;
        });
    }

    public Optional<Ticket> exit(String ticketId) {
        Ticket ticket = activeTickets.remove(ticketId);
        if (ticket != null) {
            ticket.getSpot().vacate();
            ticket.close(LocalDateTime.now());
        }
        return Optional.ofNullable(ticket);
    }

    public Map<Integer, Long> occupancyByFloor() {
        return floors.stream()
                .flatMap(f -> f.getSpots().stream())
                .filter(s -> s.getStatus() == SpotStatus.OCCUPIED)
                .collect(Collectors.groupingBy(Spot::getFloorNumber, Collectors.counting()));
    }
}