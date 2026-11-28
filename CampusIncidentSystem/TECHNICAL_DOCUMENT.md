# Campus Incident Notification and Response Management System

## 1. Project Title

**Campus Incident Notification and Response Management System**

Laboratory 3: Behavioral Design Patterns  
Programming language: Java  
Application type: Console application

## 2. Group Members and Responsibilities

Replace the placeholders with each member's complete name and update the responsibilities to match the work your group actually completed.

| Member | Complete name | Responsibility |
|---|---|---|
| 1 | [Enter complete name] | Coordinated the project and implemented the application menu in `CampusIncidentApplication`. |
| 2 | [Enter complete name] | Implemented incident data, status, and priority in the model classes. |
| 3 | [Enter complete name] | Implemented notification strategies and `NotificationContext`. |
| 4 | [Enter complete name] | Implemented observer interfaces and concrete subscriber classes. |
| 5 | [Enter complete name] | Implemented incident creation and lookup in `IncidentManager`; helped test workflows. |
| 6 | [Enter complete name] | Prepared the UML diagram, technical documentation, screenshots, and presentation materials. |

The laboratory instructions specify groups of 3–5 members, while this group has six. Confirm with the instructor that a six-member group is accepted.

## 3. System Overview

The system is a Java console application for recording campus incidents and notifying people who need to know about them. A report contains an automatically assigned ID, title, description, location, priority, and status. New incidents start with the `REPORTED` status.

When creating an incident, the user selects an email, SMS, or in-app notification strategy. The selected strategy prints a simulated notification to the console; the application does not send real email or SMS messages.

Users can subscribe or unsubscribe the Laboratory Technician, IT Support Staff, and Department Coordinator for an incident. When its status changes, the incident notifies its currently subscribed observers.

## 4. Implemented Functionalities

- Create an incident report with a generated ID, title, description, location, and Low, Medium, or High priority.
- Select and execute an email, SMS, or in-app notification strategy.
- View all saved incidents, including status and subscriber count.
- Subscribe or unsubscribe one of three observer roles for an incident.
- Change an incident's status to Reported, In Progress, or Resolved.
- Automatically notify active subscribers when the status changes.
- Keep incidents and subscribers in memory while the application is running.

## 5. Strategy Pattern Implementation

The Strategy Pattern is used to vary how a newly created incident is announced:

- `NotificationStrategy` declares `notifyIncident(Incident)`.
- `EmailNotificationStrategy`, `SmsNotificationStrategy`, and `InAppNotificationStrategy` each implement that method with their own simulated console output.
- `NotificationContext` holds the selected `NotificationStrategy` and calls it through `executeStrategy(Incident)`.
- In `CampusIncidentApplication.createIncident()`, the user's menu selection chooses a strategy from `strategyOptions`, creates the context, and executes the notification.

The application therefore invokes the strategy through the shared interface rather than embedding each notification's behavior in the incident creation logic.

## 6. Observer Pattern Implementation

The Observer Pattern is used to notify subscribers about incident status changes:

- `IncidentSubject` defines `attach`, `detach`, and `notifyObservers`.
- `IncidentObserver` defines `update(Incident, previousStatus, newStatus)`.
- `Incident` implements `IncidentSubject` and keeps its own list of subscribed observers.
- `LaboratoryTechnician`, `ITSupportStaff`, and `DepartmentCoordinator` implement `IncidentObserver` and print their own update messages.
- `Incident.setStatus()` saves the new status and calls `notifyObservers()` when the status actually changes.
- `attach()` avoids adding the same observer twice; `detach()` removes the observer so it will not receive later updates.

Observers are attached to individual incidents, so subscriptions for one report do not automatically subscribe them to another.

## 7. How the Patterns Work Together

The two patterns handle separate notification needs in one application:

1. `IncidentManager.createIncident()` creates and stores a new incident.
2. `CampusIncidentApplication.createIncident()` selects a `NotificationStrategy` and asks `NotificationContext` to announce the new report.
3. The user can attach subscribers to that incident.
4. Later, `CampusIncidentApplication.updateIncidentStatus()` calls `Incident.setStatus()`.
5. The incident notifies its current observers through `IncidentSubject`; it does not select or call individual observer notification classes itself.

The Strategy Pattern handles the chosen channel for the initial incident notification. The Observer Pattern handles automatic status updates to the incident's subscribers. Changing the concrete strategy does not require changing observer classes, and changing observers does not require changing the strategy implementations.

## 8. UML Class Diagram

The PlantUML source for the class diagram is in [UML.puml](./UML.puml). Open that file with a PlantUML viewer or extension to render the diagram.

The diagram should show these main relationships:

- `NotificationStrategy` is implemented by `EmailNotificationStrategy`, `SmsNotificationStrategy`, and `InAppNotificationStrategy`.
- `NotificationContext` uses a `NotificationStrategy`.
- `IncidentSubject` is implemented by `Incident`; `Incident` keeps a collection of `IncidentObserver` subscribers.
- `IncidentObserver` is implemented by `LaboratoryTechnician`, `ITSupportStaff`, and `DepartmentCoordinator`.
- `IncidentManager` creates and stores incidents; `CampusIncidentApplication` coordinates user input and invokes the manager and notification context.

## 9. Screenshots of the Running Application

Add screenshots captured from your group's actual application run before submission. The sample workflow below can be used to produce them:

1. Start the application and capture the main menu.
2. Create an incident, choose a priority and notification method, and capture the notification output.
3. Subscribe the three default observers and change the status to In Progress; capture the three update messages.
4. Unsubscribe the Laboratory Technician and change the status to Resolved; capture that only the other two observers receive the update.
5. Optionally capture the incident list showing the final status and subscriber count.

**Screenshot 1 – Main menu and incident creation:**  
[Insert screenshot captured from the running application]

**Screenshot 2 – Selected notification strategy output:**  
[Insert screenshot captured from the running application]

**Screenshot 3 – Status update sent to all three subscribers:**  
[Insert screenshot captured from the running application]

**Screenshot 4 – Status update after the Laboratory Technician unsubscribes:**  
[Insert screenshot captured from the running application]

To run the application from the project folder in PowerShell:

```powershell
$files = Get-ChildItem -Recurse -Filter *.java -Path .\src | ForEach-Object { $_.FullName }
javac -d .\out $files
java -cp .\out com.campusincident.app.CampusIncidentApplication
```

Use the Windows screenshot shortcut or your screen-capture tool to capture the console while it displays each result. Replace the placeholders above with the resulting image files.

## 10. Challenges Encountered and Resolutions

Use this section as a draft and revise it to describe challenges your group actually encountered:

| Challenge | How it was addressed |
|---|---|
| Keeping notification-channel behavior separate from incident management | The team defined `NotificationStrategy` and implemented each channel in its own class. `NotificationContext` executes whichever strategy the user selects. |
| Ensuring only subscribed people receive status updates | Each `Incident` maintains its own observer list. The `attach` and `detach` methods manage that list, and `setStatus` triggers notifications after a change. |
| Demonstrating both patterns without coupling them together | The selected strategy is used when the incident is created; status changes are handled separately by the incident's observer notifications. |
| Coordinating work and explaining the source code across six members | Assign each member a responsibility, review the complete application together, and have every member explain both patterns and at least one implementation area. |

---

Before submitting, replace the member-name placeholders, verify responsibilities and challenges with the group, confirm the six-member group size with the instructor, and insert the actual screenshots.
