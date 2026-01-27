package org.example;

public class AttendanceRecord {
    private String sessionId;
    private String studentId;
    private boolean present;

    public AttendanceRecord(String sessionId, String studentId, boolean present) {
        this.sessionId = sessionId;
        this.studentId = studentId;
        this.present = present;
    }

    public String getSessionId() { return sessionId; }
    public String getStudentId() { return studentId; }
    public boolean isPresent() { return present; }
}

