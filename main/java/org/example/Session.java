package org.example;

import java.util.Date;
import java.util.List;

public class Session {
    private String sessionId;
    private String mentorId;
    private Date date;
    private List<String> topics;
    private String notes;

    public Session(String sessionId, String mentorId, Date date, List<String> topics, String notes) {
        this.sessionId = sessionId;
        this.mentorId = mentorId;
        this.date = date;
        this.topics = topics;
        this.notes = notes;
    }

    public String getSessionId() { return sessionId; }
    public String getMentorId() { return mentorId; }
    public List<String> getTopics() { return topics; }
    public String getNotes() { return notes; }
}
