package com.mits.model.vehicle;

public class Rental {
    String rentalId;
    Customer customer;
    Vehicle vehicle;
    int days;
    double totalAmount;

    public Rental(String rentalId, Customer customer, Vehicle vehicle, int days) {
        this.rentalId = rentalId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.days = days;
        this.totalAmount = vehicle.calculateRent(days);
    }

    public String toString() {
        return rentalId + " | " +
                customer.name + " | " +
                vehicle.name + " | " +
                days + " days | " +
                totalAmount;
    }
}