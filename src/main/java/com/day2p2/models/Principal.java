package com.day2p2.models;

public class Principal extends Teacher {
    private final double allowance;

    public Principal(String staffId, String name, String subject, double baseSalary, double incentive, double allowance) {
        super(staffId, name, subject, baseSalary, incentive);
        this.allowance = allowance;
    }

    public double getGrossSalary() {
        return getBaseSalary() + getIncentive() + allowance;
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
        System.out.println("Principal ID: " + getStaffId());
        System.out.println("Name        : " + getName());
        System.out.println("Role        : Principal");
        System.out.println("Subject     : " + getSubject());
        System.out.println("Base Pay    : " + formatCurrency(getBaseSalary()));
        System.out.println("Incentive   : " + formatCurrency(getIncentive()));
        System.out.println("Allowance   : " + formatCurrency(allowance));
        System.out.println("Tax (12%)   : " + formatCurrency(getTaxAmount()));
        System.out.println("Net Salary  : " + formatCurrency(calculateSalary()));
    }
}
