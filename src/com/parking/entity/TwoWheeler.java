package com.parking.entity;

public class TwoWheeler extends Vehicle {
    public TwoWheeler(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
    }

    @Override
    public double calculateFee(long minutesParked) {
        return Math.ceil(minutesParked / 60.0) * 10; // ₹10/hr
    }
}
