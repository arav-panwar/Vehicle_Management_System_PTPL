package com.vehicle.management.system;

class Bike extends Vehicle {

    double mileage;

    public Bike(int vehicleId, String vehicleName, double price, String fuelType, double mileage){
        super(vehicleId,vehicleName,price,fuelType);
        this.mileage = mileage;
    }


    @Override
    double calculateRunningCost() {
        return 100/mileage;
    }

    @Override
    public void displayVehicleDetails(){
        super.displayVehicleDetails();
        System.out.println("Mileage: " + mileage);
    }
}
