package com.mits.model.vehicle;

public class Car extends Vehicle {

    int seats;

    public Car(String id, String name, double rentPerDay, int seats) {
        super(id, name, rentPerDay);
        this.seats = seats;
    }
}