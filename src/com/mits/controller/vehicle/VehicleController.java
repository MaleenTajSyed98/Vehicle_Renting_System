package com.mits.controller.vehicle;

import java.util.ArrayList;
import java.util.Scanner;

import com.mits.model.vehicle.*;

public class VehicleController {

    ArrayList<Vehicle> vehicles = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void addVehicle() {

        System.out.println("1.Car 2.Bike 3.Truck");
        int type = sc.nextInt();

        System.out.println("Enter ID:");
        String id = sc.next();
        sc.nextLine();
        System.out.println("Enter Name:");
        String name = sc.next();

        System.out.println("Enter Rent:");
        double rent = sc.nextDouble();

        Vehicle v = null;

        switch (type) {

            case 1:
                System.out.println("Seats:");
                int seats = sc.nextInt();
                v = new Car(id, name, rent, seats);
                break;

            case 2:
                System.out.println("Engine cc:");
                int cc = sc.nextInt();
                v = new Bike(id, name, rent, cc);
                break;

            case 3:
                System.out.println("Load capacity:");
                int load = sc.nextInt();
                v = new Truck(id, name, rent, load);
                break;
        }

        vehicles.add(v);
        System.out.println("****Vehicle Added****");
    }

    public void viewVehicles() {
        for (Vehicle v : vehicles) {
            System.out.println(v);
        }
    }

    public Vehicle getVehicleById(String id) {
        for (Vehicle v : vehicles) {
            if (v.getId().equals(id)) {
                return v;
            }
        }
        return null;
    }
}