package com.day2p2.models;

public class AdminStaff extends Staff {
    private final double baseSalary;
    private final double overtimeHours;
    private final double hourlyRate;

    public AdminStaff(String staffId, String name, double baseSalary, double overtimeHours, double hourlyRate) {
        super(staffId, name);
        this.baseSalary = baseSalary;
        this.overtimeHours = overtimeHours;
        this.hourlyRate = hourlyRate;
    }

    public double getGrossSalary() {
        return baseSalary + (overtimeHours * hourlyRate);
    }

    public double getTaxAmount() {
        return getGrossSalary() * 0.12;
    }

    @Override
    public double calculateSalary() {
        return getGrossSalary() - getTaxAmount();
    }

    @Override
    public void displayDetails() {
        System.out.println("-------------------------------");
        System.out.println("Admin Staff ID: " + getStaffId());
        System.out.println("Name          : " + getName());
        System.out.println("Role          : AdminStaff");
        System.out.println("Base Pay      : " + formatCurrency(baseSalary));
        System.out.println("Overtime Hours: " + overtimeHours);
        System.out.println("Hourly Rate   : " + formatCurrency(hourlyRate));
        System.out.println("Tax (12%)     : " + formatCurrency(getTaxAmount()));
        System.out.println("Net Salary    : " + formatCurrency(calculateSalary()));
    }
}
