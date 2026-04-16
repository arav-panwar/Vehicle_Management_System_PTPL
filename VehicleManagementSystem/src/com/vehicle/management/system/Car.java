package com.vehicle.management.system;

class Car extends Vehicle{

    double petrolConsumption;

    public Car(int vehicleId, String vehicleName, double price, String fuelType, double petrolConsumption ){
        super(vehicleId, vehicleName, price, fuelType);
        this.petrolConsumption = petrolConsumption;

    }

    //Method overriding
    @Override
    double calculateRunningCost() {
        return petrolConsumption * 100;
    }

    //Overriding display method
    @Override
    public void displayVehicleDetails(){
        super.displayVehicleDetails();
        System.out.println("Petrol Consumption: " + petrolConsumption);
    }
}
