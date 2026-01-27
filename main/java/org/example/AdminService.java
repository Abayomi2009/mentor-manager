
package org.example;


import java.util.HashMap;
import java.util.Map;

public class AdminService {

    private Map<String, Mentor> mentors = new HashMap<>();
    private Map<String, Student> students = new HashMap<>();

    public void addMentor(Mentor mentor) {
        mentors.put(mentor.getId(), mentor);
    }

    public void addStudent(Student student) {
        students.put(student.getId(), student);
    }

    public void assignStudentToMentor(String studentId, String mentorId) {
        Student student = students.get(studentId);
        Mentor mentor = mentors.get(mentorId);

        if (student != null && mentor != null) {
            student.assignMentor(mentorId);
            mentor.assignStudent(studentId);
        }
    }

    public Mentor getMentor(String id) {
        return mentors.get(id);
    }

    public Student getStudent(String id) {
        return students.get(id);
    }
}

