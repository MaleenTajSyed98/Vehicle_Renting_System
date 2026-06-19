package com.mits.model.vehicle;

public class Bike extends Vehicle {

    int engineCapacity;

    public Bike(String id, String name, double rentPerDay, int engineCapacity) {
        super(id, name, rentPerDay);
        this.engineCapacity = engineCapacity;
    }
}