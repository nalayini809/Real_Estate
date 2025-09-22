package com.kce.bank.model;

class Person {
    private String name;
    private String phone;

    public Person(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }
}

public class Tenant extends Person {
    public Tenant(String name, String phone) {
        super(name, phone);
    }

    public void showDetails() {
        System.out.println("Tenant: " + getName() + " | Phone: " + getPhone());
    }
}
