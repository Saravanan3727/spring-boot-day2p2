package com.day2p2;

import com.day2p2.models.AdminStaff;
import com.day2p2.models.Intern;
import com.day2p2.models.Principal;
import com.day2p2.models.Teacher;
import com.day2p2.services.StaffService;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        StaffService staffService = new StaffService();

        staffService.addStaff(new Teacher("T001", "Aisha Patel", "Mathematics", 55000, 5000));
        staffService.addStaff(new AdminStaff("A001", "Ravi Kumar", 38000, 20, 45));
        staffService.addStaff(new Principal("P001", "Meera Sharma", "Leadership", 92000, 8000, 10000));
        staffService.addStaff(new Intern("I001", "Nina Roy", 12000));

        System.out.println("=== School Management System ===");
        staffService.displayAllStaff();
        System.out.println("===============================");
        System.out.printf("Total Salary Payout: $%,.2f%n", staffService.calculateTotalSalaryPayout());

        askForInteractiveEntry(staffService);
    }

    private static void askForInteractiveEntry(StaffService staffService) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("\nWould you like to add another staff member interactively? (yes/no): ");
            String answer = scanner.nextLine().trim().toLowerCase();
            if (!answer.startsWith("y")) {
                System.out.println("Program complete. Thank you!");
                return;
            }

            System.out.print("Enter staff type (teacher/admin/principal/intern): ");
            String type = scanner.nextLine().trim().toLowerCase();
            System.out.print("Enter staff ID: ");
            String id = scanner.nextLine().trim();
            System.out.print("Enter name: ");
            String name = scanner.nextLine().trim();

            switch (type) {
                case "teacher" -> addTeacher(scanner, staffService, id, name);
                case "admin" -> addAdminStaff(scanner, staffService, id, name);
                case "principal" -> addPrincipal(scanner, staffService, id, name);
                case "intern" -> addIntern(scanner, staffService, id, name);
                default -> System.out.println("Unknown staff type. No staff added.");
            }

            System.out.println("\nUpdated staff list:");
            staffService.displayAllStaff();
            System.out.printf("Total Salary Payout: $%,.2f%n", staffService.calculateTotalSalaryPayout());
        }
    }

    private static void addTeacher(Scanner scanner, StaffService service, String id, String name) {
        System.out.print("Enter subject: ");
        String subject = scanner.nextLine().trim();
        System.out.print("Enter base salary: ");
        double baseSalary = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Enter incentive: ");
        double incentive = Double.parseDouble(scanner.nextLine().trim());
        service.addStaff(new Teacher(id, name, subject, baseSalary, incentive));
    }

    private static void addAdminStaff(Scanner scanner, StaffService service, String id, String name) {
        System.out.print("Enter base salary: ");
        double baseSalary = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Enter overtime hours: ");
        double overtimeHours = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Enter hourly rate: ");
        double hourlyRate = Double.parseDouble(scanner.nextLine().trim());
        service.addStaff(new AdminStaff(id, name, baseSalary, overtimeHours, hourlyRate));
    }

    private static void addPrincipal(Scanner scanner, StaffService service, String id, String name) {
        System.out.print("Enter subject: ");
        String subject = scanner.nextLine().trim();
        System.out.print("Enter base salary: ");
        double baseSalary = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Enter incentive: ");
        double incentive = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Enter allowance: ");
        double allowance = Double.parseDouble(scanner.nextLine().trim());
        service.addStaff(new Principal(id, name, subject, baseSalary, incentive, allowance));
    }

    private static void addIntern(Scanner scanner, StaffService service, String id, String name) {
        System.out.print("Enter stipend: ");
        double stipend = Double.parseDouble(scanner.nextLine().trim());
        service.addStaff(new Intern(id, name, stipend));
    }
}
