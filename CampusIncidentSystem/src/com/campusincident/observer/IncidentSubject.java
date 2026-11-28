package com.campusincident.observer;

public interface IncidentSubject {
    void attach(IncidentObserver observer);
    void detach(IncidentObserver observer);
    void notifyObservers(String previousStatus, String newStatus);
}
