package com.mits.controller.vehicle;

import java.util.ArrayList;
import java.util.Scanner;

import com.mits.model.vehicle.*;

public class RentalController {

    ArrayList<Rental> rentals = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    private VehicleController vc ;
    private CustomerController cc ;
    

    public RentalController(VehicleController vc, CustomerController cc) {
		super();
		this.vc = vc;
		this.cc = cc;
	}

	public void rentVehicle() {

        System.out.println("Enter Customer ID:");
        String cid = sc.next();

        System.out.println("Enter Vehicle ID:");
        String vid = sc.next();

        System.out.println("Enter Days:");
        int days = sc.nextInt();

        Customer c = cc.getCustomerById(cid);
        Vehicle v = vc.getVehicleById(vid);

        if (c == null || v == null || !v.isAvailable()) {
            System.out.println("Invalid request");
            return;
        }

        v.setAvailable(false);

        Rental r = new Rental("R" + (rentals.size() + 1), c, v, days);
        rentals.add(r);

        System.out.println("****Vehicle Rented Successfully****");
    }

    public void returnVehicle() {

        System.out.println("Enter Vehicle ID:");
        String vid = sc.next();

        Vehicle v = vc.getVehicleById(vid);

        if (v != null) {
            v.setAvailable(true);
            System.out.println("****Vehicle Returned****");
        }
    }

    public void showHistory() {
    	System.out.println("Id | Customer | Vehicle | Days | Total Rent");
        for (Rental r : rentals) {
            System.out.println(r);
        }
    }
}