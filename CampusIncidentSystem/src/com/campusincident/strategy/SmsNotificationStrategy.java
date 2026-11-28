package com.campusincident.strategy;

import com.campusincident.model.Incident;

public class SmsNotificationStrategy implements NotificationStrategy {
    @Override
    public void notifyIncident(Incident incident) {
        System.out.println("[SMS] To: registered campus responders");
        System.out.println("[SMS] Incident #" + incident.getId() + ": " + incident.getTitle()
                + " at " + incident.getLocation()
                + " (" + incident.getPriority() + ")");
    }
}
