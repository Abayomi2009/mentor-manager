package org.example;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        AdminService admin = new AdminService();
        SessionService sessionService = new SessionService();
        AttendanceService attendanceService = new AttendanceService();

        // Create mentor & student
        Mentor mentor = new Mentor("M1", "Mr. Ayo");
        Student student = new Student("S1", "Abayomi");

        admin.addMentor(mentor);
        admin.addStudent(student);

        // Assign student to mentor
        admin.assignStudentToMentor("S1", "M1");

        // Create a session
        Session session = sessionService.createSession(
                "SESS1",
                "M1",
                Arrays.asList("Java Basics", "OOP Concepts"),
                "Student should revise encapsulation"
        );

        // Mark attendance
        attendanceService.markAttendance("SESS1", "S1", true);

        // Output
        System.out.println("Student mentor: " + admin.getStudent("S1").getMentorId());
        System.out.println("Session topics: " + session.getTopics());
        System.out.println("Attendance marked: " + attendanceService.getAttendance("SESS1", "S1").isPresent());
    }
}
