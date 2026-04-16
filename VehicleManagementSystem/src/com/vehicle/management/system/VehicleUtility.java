package com.vehicle.management.system;

class VehicleUtility{
    static void printTotalVehicles(){
        System.out.println("Total Vehicles created: " + Vehicle.totalVehicles);
    }

    static void sortVehiclesByPrices(Vehicle[] vehicles, int count) {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 1 + i; j < count; j++) {
                if(vehicles[i].price > vehicles[j].price){
                    Vehicle temp = vehicles[i];
                    vehicles[i] = vehicles[j];
                    vehicles[j] = temp;
                }
            }
        }
        System.out.println("Vehicles Sorted by price.");
        System.out.println("________________________");
    }
}


