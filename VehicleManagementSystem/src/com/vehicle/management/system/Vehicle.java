package com.vehicle.management.system;

abstract class Vehicle {

    // Instance Variable
    int vehicleId;
    String vehicleName;
    double price;
    String fuelType;

    static int totalVehicles = 0; //Static variable
    ServiceRecord serviceRecord;

    //Constructor
    Vehicle(int vehicleId, String vehicleName, double price, String fuelType) {
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.price = price;
        this.fuelType = fuelType;

        totalVehicles++;
    }
    // Abstract Method
    abstract double calculateRunningCost();

    //Concrete Method
    public void displayVehicleDetails(){
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Vehicle Name: " + vehicleName);
        System.out.println("Price: " + price);
        System.out.println("Fuel Type: " + fuelType);
    }

    // Static Nested Class
    static class ServiceRecord{

        String date;
        double cost;
        String center;

        ServiceRecord(String date, double cost, String center){
            this.date = date;
            this.cost = cost;
            this.center = center;
        }

        void displayServiceDetails(){
            System.out.println("Service Date: " + date);
            System.out.println("Service Cost: " + cost);
            System.out.println("Service Center: " + center);
        }
    }
}
