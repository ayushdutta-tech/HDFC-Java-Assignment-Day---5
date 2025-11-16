package com.parking.entity;

public class FourWheeler extends Vehicle {
    public FourWheeler(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
    }

    @Override
    public double calculateFee(long minutesParked) {
        return Math.ceil(minutesParked / 60.0) * 20; // ₹20/hr
    }
}
