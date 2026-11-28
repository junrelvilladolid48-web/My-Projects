package com.campusincident.strategy;

import com.campusincident.model.Incident;

public class EmailNotificationStrategy implements NotificationStrategy {
    @Override
    public void notifyIncident(Incident incident) {
        System.out.println("[EMAIL] To: campus-notifications@university.edu");
        System.out.println("[EMAIL] Subject: Incident #" + incident.getId() + " - " + incident.getTitle());
        System.out.println("[EMAIL] Message: " + incident.getDescription());
        System.out.println("[EMAIL] Location: " + incident.getLocation()
                + " | Priority: " + incident.getPriority()
                + " | Status: " + incident.getStatus());
    }
}
