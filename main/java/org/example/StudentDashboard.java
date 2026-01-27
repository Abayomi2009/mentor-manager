package org.example;
public class StudentDashboard {

    public static void show(String studentId) {
        System.out.println("\n===== STUDENT DASHBOARD =====");
        System.out.println("Welcome, " + studentId);
        System.out.println("1. View Assigned Mentor");
        System.out.println("2. View Attendance History");
        System.out.println("3. View Topics Covered");
        System.out.println("4. View Mentor Comments");
        System.out.println("5. Logout");
    }
}