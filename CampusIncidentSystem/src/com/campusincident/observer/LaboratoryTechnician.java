package com.campusincident.observer;

import com.campusincident.model.Incident;

public class LaboratoryTechnician implements IncidentObserver {
    @Override
    public void update(Incident incident, String previousStatus, String newStatus) {
        System.out.println("[UPDATE] Laboratory Technician: Incident #" + incident.getId()
                + " changed from " + previousStatus + " to " + newStatus + ".");
    }
}
