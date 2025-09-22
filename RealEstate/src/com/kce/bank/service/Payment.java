package com.kce.bank.service;

import com.kce.bank.model.RentInvoice;

public class Payment {
    private RentInvoice invoice;
    private double amount;

    public Payment(RentInvoice invoice, double amount) {
        this.invoice = invoice;
        this.amount = amount;

        if (amount >= invoice.getTotal()) {
            invoice.markPaid();
            System.out.println("Payment successful! Invoice cleared.");
        } else {
            System.out.println("Payment failed. Amount is less than required.");
        }
    }
}
