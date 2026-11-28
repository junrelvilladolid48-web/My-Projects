package com.campusincident.strategy;

import com.campusincident.model.Incident;

public class InAppNotificationStrategy implements NotificationStrategy {
    @Override
    public void notifyIncident(Incident incident) {
        System.out.println("[IN-APP] Campus Incident Alert");
        System.out.println("[IN-APP] #" + incident.getId() + " " + incident.getTitle()
                + " - " + incident.getStatus()
                + " - " + incident.getLocation());
    }
}
