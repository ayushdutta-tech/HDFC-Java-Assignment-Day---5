package com.parking.role;

import com.parking.entity.Vehicle;
import com.parking.service.SmartParkingSystem;

public class RegularUser implements User {
    private SmartParkingSystem system;

    public RegularUser(SmartParkingSystem system) {
        this.system = system;
    }

    public void parkVehicle(String name, String number, String mobile, Vehicle v) {
        try {
            system.vehicleEntry(name, number, mobile, v);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void unparkVehicle(String number) {
        try {
            system.vehicleExit(number);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    @Override
    public void performActions() {
        // Could show menu options in CLI
    }
}
