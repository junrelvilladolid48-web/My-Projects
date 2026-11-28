package com.campusincident.observer;

import com.campusincident.model.Incident;

public interface IncidentObserver {
    void update(Incident incident, String previousStatus, String newStatus);
}
