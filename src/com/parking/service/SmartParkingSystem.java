package com.parking.service;

import com.parking.entity.*;
import com.parking.exception.*;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Pattern;

public class SmartParkingSystem {
    private static final int TOTAL_SLOTS = 20;
    private Queue<String> availableSlots = new LinkedList<>();
    private Map<String, ParkingDetails> activeParkings = new HashMap<>();
    private Set<String> parkedVehicles = new HashSet<>();

    public SmartParkingSystem() {
        for (int i = 1; i <= TOTAL_SLOTS; i++) {
            availableSlots.offer("P" + i);
        }
    }

    public void vehicleEntry(String ownerName, String vehicleNumber, String mobile, Vehicle vehicle)
            throws InvalidVehicleNumberException, InvalidMobileNumberException, ParkingFullException {

        validateVehicleNumber(vehicleNumber);
        validateMobileNumber(mobile);

        if (availableSlots.isEmpty()) throw new ParkingFullException("Parking lot is full!");
        if (parkedVehicles.contains(vehicleNumber)) {
            System.out.println("Vehicle already parked.");
            return;
        }

        String slot = availableSlots.poll();
        ParkingDetails details = new ParkingDetails(vehicle, slot);
        activeParkings.put(vehicleNumber, details);
        parkedVehicles.add(vehicleNumber);

        System.out.println("Vehicle added: " + vehicleNumber + " | Slot: " + slot + " | Entry Time: " + details.getEntryTime());
    }

    public void vehicleExit(String vehicleNumber) throws VehicleNotFoundException {
        ParkingDetails details = activeParkings.remove(vehicleNumber);

        if (details == null) throw new VehicleNotFoundException("Vehicle not found!");

        LocalDateTime exitTime = LocalDateTime.now();
        long minutes = Duration.between(details.getEntryTime(), exitTime).toMinutes();
        double fee = details.getVehicle().calculateFee(minutes);

        availableSlots.offer(details.getSlotId());
        parkedVehicles.remove(vehicleNumber);

        System.out.println("Vehicle exited: " + vehicleNumber + " | Duration: " + minutes + " mins | Fee: ₹" + fee);
    }

    public void showCurrentlyParkedVehicles() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
        activeParkings.values().forEach(p -> {
            System.out.println(p.getVehicle().getVehicleNumber() + " (" + p.getVehicle().getClass().getSimpleName()
                    + ") - Since: " + p.getEntryTime().format(formatter));
        });
    }

    public void generateAdminReport() {
        System.out.println("[Admin Report]");
        System.out.println("Total Vehicles Parked: " + activeParkings.size());

        long electricCount = activeParkings.values().stream()
                .filter(p -> p.getVehicle() instanceof ElectricVehicle)
                .count();
        System.out.println("Electric Vehicles: " + electricCount);

        long longParked2W = activeParkings.values().stream()
                .filter(p -> p.getVehicle() instanceof TwoWheeler)
                .filter(p -> Duration.between(p.getEntryTime(), LocalDateTime.now()).toHours() > 3)
                .count();
        System.out.println("2-Wheelers > 3 hours: " + longParked2W);
    }

    private void validateVehicleNumber(String vehicleNumber) throws InvalidVehicleNumberException {
        vehicleNumber = vehicleNumber.toUpperCase(); // Fix lowercase input
        if (!Pattern.matches("^[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}$", vehicleNumber)) {
            throw new InvalidVehicleNumberException("Invalid vehicle number format.");
        }
    }


    private void validateMobileNumber(String mobile) throws InvalidMobileNumberException {
        if (!Pattern.matches("^\\d{10}$", mobile)) {
            throw new InvalidMobileNumberException("Invalid mobile number.");
        }
    }
}
