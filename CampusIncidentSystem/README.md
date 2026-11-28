# Campus Incident Notification and Response System

A Java console application demonstrating the Strategy and Observer behavioral design patterns.

## Requirements

- Java JDK 17 or later

## Compile

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java -Path src | ForEach-Object -ExpandProperty FullName)
```

## Run

```powershell
java -cp out com.campusincident.app.CampusIncidentApplication
```

## Implemented Patterns

### Strategy Pattern

`NotificationStrategy` declares `notifyIncident(Incident)`. `EmailNotificationStrategy`, `SmsNotificationStrategy`, and `InAppNotificationStrategy` implement the behavior independently. `NotificationContext` stores and executes a selected strategy, allowing notification behavior to change without modifying incident management logic.

### Observer Pattern

`IncidentSubject` declares attach, detach, and notify operations. `Incident` is the concrete subject and maintains subscribed observers. `IncidentObserver` declares `update(...)`. `LaboratoryTechnician`, `ITSupportStaff`, and `DepartmentCoordinator` are concrete observers. Calling `Incident.setStatus(...)` changes the status and notifies only active subscribers.

## Demonstration Sequence

1. Create an incident and select a notification strategy.
2. Subscribe the three default observers.
3. Update the incident to In Progress.
4. Unsubscribe Laboratory Technician.
5. Update the incident to Resolved.
6. Confirm that only IT Support Staff and Department Coordinator receive the final update.
