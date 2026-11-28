package com.campusincident.strategy;

import com.campusincident.model.Incident;

public class NotificationContext {
    private NotificationStrategy strategy;

    public NotificationContext(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    public void executeStrategy(Incident incident) {
        if (strategy == null) {
            throw new IllegalStateException("A notification strategy has not been selected.");
        }
        strategy.notifyIncident(incident);
    }
}
