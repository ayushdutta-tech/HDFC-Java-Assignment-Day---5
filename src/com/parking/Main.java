package com.parking;

import com.parking.entity.*;
import com.parking.exception.*;
import com.parking.service.SmartParkingSystem;

public class Main {
    public static void main(String[] args) {
        SmartParkingSystem system = new SmartParkingSystem();

        try {
            // Create a few vehicles
            Vehicle v1 = new TwoWheeler("Alice", "MH12AB1234", "9876543210");
            Vehicle v2 = new FourWheeler("Bob", "MH14XY5678", "9123456789");
            Vehicle v3 = new ElectricVehicle("Charlie", "DL01CD4321", "9999999999");

            // Park vehicles
            system.vehicleEntry(v1.getownerName(), v1.getVehicleNumber(), v1.getmobileNumber(), v1);
            system.vehicleEntry(v2.getownerName(), v2.getVehicleNumber(), v2.getmobileNumber(), v2);
            system.vehicleEntry(v3.getownerName(), v3.getVehicleNumber(), v3.getmobileNumber(), v3);

            // Show parked vehicles
            System.out.println("\n--- Vehicles Currently Parked ---");
            system.showCurrentlyParkedVehicles();

            // Exit one vehicle
            System.out.println("\n--- Vehicle Exit ---");
            system.vehicleExit(v2.getVehicleNumber());

            // Show updated parked vehicles
            System.out.println("\n--- Updated Vehicles Parked ---");
            system.showCurrentlyParkedVehicles();

            // Admin report
            System.out.println("\n--- Admin Report ---");
            system.generateAdminReport();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
