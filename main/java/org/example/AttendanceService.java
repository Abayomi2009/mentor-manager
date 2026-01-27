package org.example;

import java.util.HashMap;
import java.util.Map;

public class AttendanceService {

    private Map<String, AttendanceRecord> attendanceDB = new HashMap<>();

    public void markAttendance(String sessionId, String studentId, boolean present) {
        AttendanceRecord record = new AttendanceRecord(sessionId, studentId, present);
        attendanceDB.put(sessionId + "_" + studentId, record);
    }

    public AttendanceRecord getAttendance(String sessionId, String studentId) {
        return attendanceDB.get(sessionId + "_" + studentId);
    }
}

