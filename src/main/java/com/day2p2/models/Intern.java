package com.day2p2.models;

public class Intern extends Staff {
    private final double stipend;

    public Intern(String staffId, String name, double stipend) {
        super(staffId, name);
        this.stipend = stipend;
    }

    @Override
    public double calculateSalary() {
        return stipend;
    }

    @Override
    public void displayDetails() {
        System.out.println("-------------------------------");
        System.out.println("Intern ID : " + getStaffId());
        System.out.println("Name      : " + getName());
        System.out.println("Role      : Intern");
        System.out.println("Stipend   : " + formatCurrency(stipend));
        System.out.println("Tax       : " + formatCurrency(0));
        System.out.println("Net Salary: " + formatCurrency(calculateSalary()));
    }
}
