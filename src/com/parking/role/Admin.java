package com.parking.role;

import com.parking.service.SmartParkingSystem;

public class Admin implements User {
    private SmartParkingSystem system;

    public Admin(SmartParkingSystem system) {
        this.system = system;
    }

    @Override
    public void performActions() {
        system.showCurrentlyParkedVehicles();
        system.generateAdminReport();
    }
}
