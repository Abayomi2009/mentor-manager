package org.example;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class SessionService {

    private List<Session> allSessions = new ArrayList<>();

    public Session createSession(String sessionId, String mentorId, List<String> topics, String notes) {
        Session session = new Session(sessionId, mentorId, new Date(), topics, notes);
        allSessions.add(session);
        return session;
    }

    public List<Session> getSessionsByMentor(String mentorId) {
        List<Session> result = new ArrayList<>();
        for (Session s : allSessions) {
            if (s.getMentorId().equals(mentorId)) {
                result.add(s);
            }
        }
        return result;
    }
}
