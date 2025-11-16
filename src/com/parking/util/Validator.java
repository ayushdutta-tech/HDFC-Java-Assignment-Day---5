package com.parking.util;

import java.util.regex.Pattern;

public class Validator {

    public static boolean isValidVehicleNumber(String vehicleNumber) {
        return Pattern.matches("^[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}$", vehicleNumber);
    }

    public static boolean isValidMobileNumber(String mobile) {
        return Pattern.matches("^\\d{10}$", mobile);
    }

    public static boolean isValidOwnerName(String name) {
        return Pattern.matches("^[A-Za-z ]+$", name);
    }
}
