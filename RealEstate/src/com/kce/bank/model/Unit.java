package com.kce.bank.model;

public class Unit {
    private String unitNumber;
    private boolean occupied;

    public Unit(String unitNumber) {
        this.unitNumber = unitNumber;
        this.occupied = false;
    }

    public String getUnitNumber() { return unitNumber; }
    public boolean isOccupied() { return occupied; }

    public void markOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    public void showDetails() {
        String status = occupied ? "Occupied" : "Vacant";
        System.out.println("Unit " + unitNumber + " | Status: " + status);
    }
}
