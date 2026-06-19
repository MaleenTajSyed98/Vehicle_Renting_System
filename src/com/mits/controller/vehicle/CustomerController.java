package com.mits.controller.vehicle;
import java.util.ArrayList;
import java.util.Scanner;
import com.mits.model.vehicle.Customer;
public class CustomerController {
	
    ArrayList<Customer> customers = new ArrayList<>();
    
    Scanner sc = new Scanner(System.in);
    public void addCustomer() {

        System.out.println("Enter ID:");
        String id = sc.next();

        System.out.println("Enter Name:");
        String name = sc.next();

        System.out.println("Enter Phone:");
        String phone = sc.next();

        customers.add(new Customer(id, name, phone));

        System.out.println("****Customer Added****");
    }

    public void viewCustomers() {
        for (Customer c : customers) {
            System.out.println(c);
        }
    }

    public Customer getCustomerById(String id) {
        for (Customer c : customers) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }
}