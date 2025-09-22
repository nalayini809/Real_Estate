package com.kce.bank.model;

public class MaintenanceRequest {
    private Tenant tenant;
    private Unit unit;
    private String description;
    private String status;

    public MaintenanceRequest(Tenant tenant, Unit unit, String description) {
        this.tenant = tenant;
        this.unit = unit;
        this.description = description;
        this.status = "Pending";
    }

    public void showDetails() {
        System.out.println("Maintenance Request -> Tenant: " + tenant.getName() +
                " | Unit: " + unit.getUnitNumber() +
                " | Description: " + description +
                " | Status: " + status);
    }
}
