package com.day2p2.services;

import com.day2p2.models.Staff;
import java.util.ArrayList;
import java.util.List;

public class StaffService {
    private final List<Staff> staffMembers = new ArrayList<>();

    public void addStaff(Staff staff) {
        staffMembers.add(staff);
    }

    public void displayAllStaff() {
        if (staffMembers.isEmpty()) {
            System.out.println("No staff members are registered yet.");
            return;
        }

        for (Staff staff : staffMembers) {
            staff.displayDetails();
        }
    }

    public double calculateTotalSalaryPayout() {
        return staffMembers.stream()
                .mapToDouble(Staff::calculateSalary)
                .sum();
    }

    public List<Staff> getStaffMembers() {
        return new ArrayList<>(staffMembers);
    }
}
