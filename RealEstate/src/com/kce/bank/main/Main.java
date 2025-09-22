package com.kce.bank.main;

import java.util.*;
import com.kce.bank.model.*;
import com.kce.bank.service.Payment;
import com.kce.bank.exception.UnitOccupiedException;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Property> properties = new ArrayList<>();
        List<Unit> units = new ArrayList<>();
        List<Tenant> tenants = new ArrayList<>();
        List<Lease> leases = new ArrayList<>();
        List<RentInvoice> invoices = new ArrayList<>();
        List<MaintenanceRequest> requests = new ArrayList<>();

        while (true) {
            System.out.println("\nReal Estate System");
            System.out.println("1. Add Property");
            System.out.println("2. Add Unit");
            System.out.println("3. Add Tenant");
            System.out.println("4. Create Lease");
            System.out.println("5. Generate Invoice");
            System.out.println("6. Record Payment");
            System.out.println("7. Log Maintenance");
            System.out.println("8. Show Units");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Property Name: ");
                        String pname = sc.nextLine();
                        System.out.print("Enter Address: ");
                        String addr = sc.nextLine();
                        properties.add(new Property(pname, addr));
                        break;

                    case 2:
                        System.out.print("Enter Unit Number: ");
                        String un = sc.nextLine();
                        units.add(new Unit(un));
                        break;

                    case 3:
                        System.out.print("Enter Tenant Name: ");
                        String tname = sc.nextLine();
                        System.out.print("Enter Phone: ");
                        String phone = sc.nextLine();
                        tenants.add(new Tenant(tname, phone));
                        break;

                    case 4:
                        if (tenants.isEmpty() || units.isEmpty()) {
                            System.out.println("Please add tenants and units first!");
                            break;
                        }
                        System.out.println("Select Tenant:");
                        for (int i = 0; i < tenants.size(); i++) {
                            System.out.print(i + ": ");
                            tenants.get(i).showDetails();
                        }
                        int tid = sc.nextInt();
                        System.out.println("Select Unit:");
                        for (int i = 0; i < units.size(); i++) {
                            System.out.print(i + ": ");
                            units.get(i).showDetails();
                        }
                        int uid = sc.nextInt();
                        System.out.print("Enter Rent Amount: ");
                        double rent = sc.nextDouble();
                        Lease lease = new Lease(tenants.get(tid), units.get(uid), rent);
                        leases.add(lease);
                        break;

                    case 5:
                        if (leases.isEmpty()) { System.out.println("No leases found."); break; }
                        System.out.println("Select Lease:");
                        for (int i = 0; i < leases.size(); i++) {
                            System.out.print(i + ": "); leases.get(i).showDetails();
                        }
                        int lid = sc.nextInt();
                        System.out.print("Late Payment? (true/false): ");
                        boolean late = sc.nextBoolean();
                        RentInvoice ri = new RentInvoice(leases.get(lid), late);
                        invoices.add(ri);
                        ri.showDetails();
                        break;

                    case 6:
                        if (invoices.isEmpty()) { System.out.println("No invoices available."); break; }
                        System.out.println("Select Invoice:");
                        for (int i = 0; i < invoices.size(); i++) {
                            System.out.print(i + ": "); invoices.get(i).showDetails();
                        }
                        int iid = sc.nextInt();
                        System.out.print("Enter Payment Amount: ");
                        double amt = sc.nextDouble();
                        new Payment(invoices.get(iid), amt);
                        break;

                    case 7:
                        if (tenants.isEmpty() || units.isEmpty()) { System.out.println("Add tenant and unit first."); break; }
                        System.out.println("Select Tenant:");
                        for (int i = 0; i < tenants.size(); i++) {
                            System.out.print(i + ": "); tenants.get(i).showDetails();
                        }
                        int tid2 = sc.nextInt();
                        System.out.println("Select Unit:");
                        for (int i = 0; i < units.size(); i++) {
                            System.out.print(i + ": "); units.get(i).showDetails();
                        }
                        int uid2 = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Describe the Issue: ");
                        String issue = sc.nextLine();
                        MaintenanceRequest mr = new MaintenanceRequest(tenants.get(tid2), units.get(uid2), issue);
                        requests.add(mr);
                        mr.showDetails();
                        break;

                    case 8:
                        for (Unit u : units) u.showDetails();
                        break;

                    case 9:
                        System.out.println("Exiting...!");
                        return;
                }
            } catch (UnitOccupiedException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
