package com.kce.bank.model;

public class Property {
    private String name;
    private String address;

    public Property(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() { return name; }
    public String getAddress() { return address; }

    public void showDetails() {
        System.out.println("Property: " + name + " | Address: " + address);
    }
}
