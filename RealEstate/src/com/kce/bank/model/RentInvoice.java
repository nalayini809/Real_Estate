package com.kce.bank.model;

public class RentInvoice {
    private Lease lease;
    private double total;
    private boolean paid;
    private double penalty;

    public RentInvoice(Lease lease, boolean late) {
        this.lease = lease;
        this.penalty = late ? 100 : 0;
        this.total = lease.getRent() + penalty;
        this.paid = false;
    }

    public void markPaid() { this.paid = true; }
    public double getTotal() { return total; }
    public boolean isPaid() { return paid; }
    public Lease getLease() { return lease; }

    public void showDetails() {
        System.out.println("🧾 Invoice -> Tenant: " + lease.getTenant().getName() +
                " | Rent: " + lease.getRent() +
                " | Penalty: " + penalty +
                " | Total: " + total +
                " | Paid: " + paid);
    }
}
