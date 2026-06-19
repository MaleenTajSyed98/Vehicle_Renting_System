package com.mits.model.vehicle;

public class Vehicle {

    protected String id;
    protected String name;
    protected double rentPerDay;
    protected boolean available = true;

    public Vehicle(String id, String name, double rentPerDay) {
        this.id = id;
        this.name = name;
        this.rentPerDay = rentPerDay;
    }

    public String getId() {
        return id;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double calculateRent(int days) {
        return rentPerDay * days;
    }

    public String toString() {
        return id + " - " + name + " - " + rentPerDay + " - " +
                (available ? "Available" : "Not Available");
    }
}