package com.mits.main2;
import java.util.Scanner;
import com.mits.controller.vehicle.*;
public class Main {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        VehicleController vc = new VehicleController();
	        CustomerController cc = new CustomerController();
	        RentalController rc = new RentalController(vc,cc);
	        while (true) {
	            System.out.print("""
	            1.Add Vehicle
	            2.View Vehicles
	            3.Add Customer
	            4.View Customers
	            5.Rent Vehicle
	            6.Return Vehicle
	            7.Rental History
	            8.Exit
	            """);
	            int ch = sc.nextInt();
	            switch (ch) {
	                case 1 -> vc.addVehicle();
	                case 2 -> vc.viewVehicles();
	                case 3 -> cc.addCustomer();
	                case 4 -> cc.viewCustomers();
	                case 5 -> rc.rentVehicle();
	                case 6 -> rc.returnVehicle();
	                case 7 -> rc.showHistory();
	                case 8 -> {
	                    System.out.println("****Exiting****");
	                    return;
	                }
	            }
	        }
	    }
	}
