package com.kce.bank.model;

import com.kce.bank.exception.UnitOccupiedException;

public class Lease {
    private Tenant tenant;
    private Unit unit;
    private double rent;
    private boolean active;

    public Lease(Tenant tenant, Unit unit, double rent) throws UnitOccupiedException {
        if (unit.isOccupied()) {
            throw new UnitOccupiedException("Cannot lease. Unit already occupied.");
        }
        this.tenant = tenant;
        this.unit = unit;
        this.rent = rent;
        this.active = true;
        unit.markOccupied(true);
        System.out.println("Lease created for " + tenant.getName() + " on Unit " + unit.getUnitNumber());
    }

    public Tenant getTenant() { return tenant; }
    public Unit getUnit() { return unit; }
    public double getRent() { return rent; }
    public boolean isActive() { return active; }

    public void showDetails() {
        System.out.println("Lease -> Tenant: " + tenant.getName() +
                " | Unit: " + unit.getUnitNumber() +
                " | Rent: " + rent +
                " | Active: " + active);
    }
}
