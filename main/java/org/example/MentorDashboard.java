package org.example;
public class MentorDashboard {
    public static void show(String mentorId) {
        System.out.println("\n===== MENTOR DASHBOARD =====");
        System.out.println("Welcome, " + mentorId);
        System.out.println("1. View Assigned Students");
        System.out.println("2. Take Attendance");
        System.out.println("3. Record Topics");
    }
}