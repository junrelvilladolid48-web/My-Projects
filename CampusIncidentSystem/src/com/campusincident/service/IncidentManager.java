package com.campusincident.service;

import com.campusincident.model.Incident;
import com.campusincident.model.IncidentPriority;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class IncidentManager {
    private final List<Incident> incidents = new ArrayList<>();
    private int nextId = 1;

    public Incident createIncident(String title, String description, String location, IncidentPriority priority) {
        Incident incident = new Incident(nextId++, title, description, location, priority);
        incidents.add(incident);
        return incident;
    }

    public List<Incident> getAllIncidents() {
        return Collections.unmodifiableList(incidents);
    }

    public Incident findById(int id) {
        for (Incident incident : incidents) {
            if (incident.getId() == id) {
                return incident;
            }
        }
        return null;
    }
}
