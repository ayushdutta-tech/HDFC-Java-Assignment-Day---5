package com.parking.entity;

import java.time.LocalDateTime;

public class ParkingDetails {
    private Vehicle vehicle;
    private String slotId;
    private LocalDateTime entryTime;

    public ParkingDetails(Vehicle vehicle, String slotId) {
        this.vehicle = vehicle;
        this.slotId = slotId;
        this.entryTime = LocalDateTime.now();
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getSlotId() {
        return slotId;
    }
}
