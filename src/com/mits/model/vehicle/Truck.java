package com.mits.model.vehicle;

public class Truck extends Vehicle {

    int loadCapacity;

    public Truck(String id, String name, double rentPerDay, int loadCapacity) {
        super(id, name, rentPerDay);
        this.loadCapacity = loadCapacity;
    }
}