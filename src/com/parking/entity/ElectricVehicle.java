package com.parking.entity;

public class ElectricVehicle extends Vehicle {
    public ElectricVehicle(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
    }

    @Override
    public double calculateFee(long minutesParked) {
        return Math.ceil(minutesParked / 60.0) * 15; // ₹15/hr discounted
    }
}
