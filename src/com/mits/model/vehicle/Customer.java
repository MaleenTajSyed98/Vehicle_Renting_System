package com.mits.model.vehicle;

public class Customer {

    String id;
    String name;
    String phone;

    public Customer(String id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public String getId() {
        return id;
    }

    public String toString() {
        return id + " - " + name + " - " + phone;
    }
}