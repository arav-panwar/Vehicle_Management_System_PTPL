package com.vehicle.management.system;

class Truck extends Vehicle {
    double loadCapacity;

    public Truck(int vehicleId, String vehicleName, double price, String fuelType, double loadCapacity){
        super(vehicleId,vehicleName,price,fuelType);
        this.loadCapacity = loadCapacity;

    }

    @Override
    double calculateRunningCost() {
        return loadCapacity * 100;
    }

    @Override
    public void displayVehicleDetails(){
        super.displayVehicleDetails();
        System.out.println("Load Capacity: " + loadCapacity);
    }
}
