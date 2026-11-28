package com.campusincident.strategy;

import com.campusincident.model.Incident;

public interface NotificationStrategy {
    void notifyIncident(Incident incident);
}
