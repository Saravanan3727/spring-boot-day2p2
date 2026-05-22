package com.day2p2.models;

public abstract class Staff {
    private final String staffId;
    private final String name;

    public Staff(String staffId, String name) {
        this.staffId = staffId;
        this.name = name;
    }

    public String getStaffId() {
        return staffId;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateSalary();

    public abstract void displayDetails();

    protected String formatCurrency(double amount) {
        return String.format("$%,.2f", amount);
    }
}
