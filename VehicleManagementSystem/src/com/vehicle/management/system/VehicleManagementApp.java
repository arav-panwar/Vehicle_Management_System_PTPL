package com.vehicle.management.system;

import java.util.Scanner;

public class VehicleManagementApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Vehicle[] vehicles = new Vehicle[100];
        int count = 0;

        int choice;

        do {

            System.out.println("\n1 Add Vehicle");
            System.out.println("2 Display Vehicles");
            System.out.println("3 Calculate Running Cost");
            System.out.println("4 Show Total Vehicles");
            System.out.println("5 Add Service Record");
            System.out.println("6 Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("1 Car  2 Bike  3 Truck");
                    int type = sc.nextInt();

                    switch(type) {


                        case 1:
                            System.out.println("_____________________________");

                            System.out.print("Enter ID: ");
                            int id = sc.nextInt();

                            System.out.print("Enter Name: ");
                            String name = sc.next();

                            System.out.print("Enter Price: ");
                            double price = sc.nextDouble();

                            System.out.print("Enter Fuel Type: ");
                            String fuel = sc.next();

                            System.out.print("Enter petrol consumption: ");
                            double pc = sc.nextDouble();

                            vehicles[count++] = new Car(id, name, price, fuel, pc);

                            System.out.println("_____________________________");
                            break;

                        case 2:
                            System.out.println("_____________________________");

                            System.out.print("Enter ID: ");
                            int id2 = sc.nextInt();

                            System.out.print("Enter Name: ");
                            String name2 = sc.next();

                            System.out.print("Enter Price: ");
                            double price2 = sc.nextDouble();

                            System.out.print("Enter Fuel Type: ");
                            String fuel2 = sc.next();

                            System.out.print("Enter mileage: ");
                            double mileage = sc.nextDouble();

                            vehicles[count++] = new Bike(id2, name2, price2, fuel2, mileage);

                            System.out.println("_____________________________");
                            break;

                        case 3:
                            System.out.println("_____________________________");

                            System.out.print("Enter ID: ");
                            int id3 = sc.nextInt();

                            System.out.print("Enter Name: ");
                            String name3 = sc.next();

                            System.out.print("Enter Price: ");
                            double price3 = sc.nextDouble();

                            System.out.print("Enter Fuel Type: ");
                            String fuel3 = sc.next();

                            System.out.print("Enter load capacity: ");
                            double load = sc.nextDouble();

                            vehicles[count++] = new Truck(id3, name3, price3, fuel3, load);
                            System.out.println("_____________________________");
                            break;

                        default:
                            System.out.println("_____________________________");
                            System.out.println("Invalid Vehicle type");
                            System.out.println("_____________________________");

                    }
                    break;

                case 2:
                    System.out.println("________________________");

                    VehicleUtility.sortVehiclesByPrices(vehicles, count);

                    for (int i = 0; i < count; i++) {
                        vehicles[i].displayVehicleDetails();

                        System.out.println("<-----------><----------->");
                        if(vehicles[i].serviceRecord != null) {
                            System.out.println("Service Record:");
                            vehicles[i].serviceRecord.displayServiceDetails();
                        }
                        System.out.println("________________________");
                    }

                    break;

                case 3:


                    System.out.print("Enter vehicle index: ");
                    int index = sc.nextInt();

                    double cost = vehicles[index].calculateRunningCost();

                    System.out.println("_________________________");
                    System.out.println("Running Cost: " + cost);
                    System.out.println("_________________________");

                    break;

                case 4:
                    System.out.println("_____________________________");

                    VehicleUtility.printTotalVehicles();
                    System.out.println("_____________________________");

                    break;

                case 5:
                    System.out.println("_____________________________");
                    System.out.println("Enter vehicle index: ");
                    int serviceIndex = sc.nextInt();

                    if(serviceIndex >= 0 && serviceIndex < count) {
                        System.out.println("Enter service date: ");
                        String date = sc.next();

                        System.out.println("Enter service cost: ");
                        double scost = sc.nextDouble();

                        System.out.println("Enter service center");
                        String center = sc.next();

                        System.out.println("__________________________________");
                        Vehicle.ServiceRecord record = new Vehicle.ServiceRecord(date, scost, center);
                        vehicles[serviceIndex].serviceRecord = record;
                        System.out.println("Service record added for vehicle: ");
                        System.out.println("__________________________________");

                    } else{
                        System.out.println("Invalid vehicle index");
                    }
                    break;

                case 6:
                    System.out.println("_____________________________");
                    System.out.println("Exiting program......");
                    System.out.println("_____________________________");
                    break;

                default:
                    System.out.println("___________________________________");
                    System.out.println("Invalid input, please try again!");
                    System.out.println("___________________________________");

            }

        } while (choice != 6);

    }
}