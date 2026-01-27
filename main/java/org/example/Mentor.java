package org.example;
import java.util.ArrayList;
import java.util.List;

public class Mentor extends User {
    private List<String> assignedStudents;

    public Mentor(String id, String name) {
        super(id, name, "mentor");
        assignedStudents = new ArrayList<>();
    }

    public void assignStudent(String studentId) {
        assignedStudents.add(studentId);
    }

    public List<String> getAssignedStudents() {
        return assignedStudents;
    }
}

