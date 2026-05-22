package com.day2p2.models;

public class Teacher extends Staff {
    private final String subject;
    private final double baseSalary;
    private final double incentive;

    public Teacher(String staffId, String name, String subject, double baseSalary, double incentive) {
        super(staffId, name);
        this.subject = subject;
        this.baseSalary = baseSalary;
        this.incentive = incentive;
    }

    public String getSubject() {
        return subject;
    }

    protected double getBaseSalary() {
        return baseSalary;
    }

    protected double getIncentive() {
        return incentive;
    }

    public double getGrossSalary() {
        return baseSalary + incentive;
    }

    public double getTaxAmount() {
        return getGrossSalary() * 0.10;
    }

    @Override
    public double calculateSalary() {
        return getGrossSalary() - getTaxAmount();
    }

    @Override
    public void displayDetails() {
        System.out.println("-------------------------------");
        System.out.println("Teacher ID: " + getStaffId());
        System.out.println("Name      : " + getName());
        System.out.println("Role      : Teacher");
        System.out.println("Subject   : " + subject);
        System.out.println("Base Pay  : " + formatCurrency(baseSalary));
        System.out.println("Incentive : " + formatCurrency(incentive));
        System.out.println("Tax (10%) : " + formatCurrency(getTaxAmount()));
        System.out.println("Net Salary: " + formatCurrency(calculateSalary()));
    }
}
