package com.campusincident.model;

import com.campusincident.observer.IncidentObserver;
import com.campusincident.observer.IncidentSubject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Incident implements IncidentSubject {
    private final int id;
    private final String title;
    private final String description;
    private final String location;
    private final IncidentPriority priority;
    private IncidentStatus status;
    private final List<IncidentObserver> observers = new ArrayList<>();

    public Incident(int id, String title, String description, String location, IncidentPriority priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.location = location;
        this.priority = priority;
        this.status = IncidentStatus.REPORTED;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public IncidentPriority getPriority() {
        return priority;
    }

    public IncidentStatus getStatus() {
        return status;
    }

    public void setStatus(IncidentStatus newStatus) {
        if (newStatus == null || newStatus == status) {
            return;
        }
        String previousStatus = status.getDisplayName();
        status = newStatus;
        notifyObservers(previousStatus, status.getDisplayName());
    }

    @Override
    public void attach(IncidentObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void detach(IncidentObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String previousStatus, String newStatus) {
        for (IncidentObserver observer : Collections.unmodifiableList(new ArrayList<>(observers))) {
            observer.update(this, previousStatus, newStatus);
        }
    }

    public int getSubscriberCount() {
        return observers.size();
    }

    @Override
    public String toString() {
        return "Incident #" + id
                + " | " + title
                + " | " + location
                + " | " + priority
                + " | " + status
                + " | Subscribers: " + observers.size();
    }
}
