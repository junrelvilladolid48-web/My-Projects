package com.campusincident.observer;

import com.campusincident.model.Incident;

public class ITSupportStaff implements IncidentObserver {
    @Override
    public void update(Incident incident, String previousStatus, String newStatus) {
        System.out.println("[UPDATE] IT Support Staff: Incident #" + incident.getId()
                + " changed from " + previousStatus + " to " + newStatus + ".");
    }
}
