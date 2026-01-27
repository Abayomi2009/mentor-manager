package org.example;

import java.util.ArrayList;
import java.util.List;

public class Student extends User {
    private String mentorId;
    private List<AttendanceRecord> attendanceHistory;

    public Student(String id, String name) {
        super(id, name, "student");
        attendanceHistory = new ArrayList<>();
    }

    public void assignMentor(String mentorId) {
        this.mentorId = mentorId;
    }

    public void addAttendance(AttendanceRecord record) {
        attendanceHistory.add(record);
    }

    public List<AttendanceRecord> getAttendanceHistory() {
        return attendanceHistory;
    }

    public String getMentorId() {
        return mentorId;
    }
}

