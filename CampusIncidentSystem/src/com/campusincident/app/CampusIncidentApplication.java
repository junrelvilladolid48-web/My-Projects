package com.campusincident.app;

import com.campusincident.model.Incident;
import com.campusincident.model.IncidentPriority;
import com.campusincident.model.IncidentStatus;
import com.campusincident.observer.DepartmentCoordinator;
import com.campusincident.observer.IncidentObserver;
import com.campusincident.observer.ITSupportStaff;
import com.campusincident.observer.LaboratoryTechnician;
import com.campusincident.service.IncidentManager;
import com.campusincident.strategy.EmailNotificationStrategy;
import com.campusincident.strategy.InAppNotificationStrategy;
import com.campusincident.strategy.NotificationContext;
import com.campusincident.strategy.NotificationStrategy;
import com.campusincident.strategy.SmsNotificationStrategy;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class CampusIncidentApplication {
    private final Scanner scanner = new Scanner(System.in);
    private final IncidentManager incidentManager = new IncidentManager();
    private final Map<Integer, IncidentObserver> observerOptions = new LinkedHashMap<>();
    private final Map<Integer, NotificationStrategy> strategyOptions = new LinkedHashMap<>();

    public CampusIncidentApplication() {
        observerOptions.put(1, new LaboratoryTechnician());
        observerOptions.put(2, new ITSupportStaff());
        observerOptions.put(3, new DepartmentCoordinator());

        strategyOptions.put(1, new EmailNotificationStrategy());
        strategyOptions.put(2, new SmsNotificationStrategy());
        strategyOptions.put(3, new InAppNotificationStrategy());
    }

    public static void main(String[] args) {
        new CampusIncidentApplication().run();
    }

    public void run() {
        while (true) {
            printMenu();
            int choice = readInt("Choose an option");
            switch (choice) {
                case 1 -> createIncident();
                case 2 -> viewIncidents();
                case 3 -> updateIncidentStatus();
                case 4 -> subscribeObserver();
                case 5 -> unsubscribeObserver();
                case 0 -> {
                    System.out.println("Exiting Campus Incident System.");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== Campus Incident Notification and Response System ===");
        System.out.println("1. Create incident report");
        System.out.println("2. View all incidents");
        System.out.println("3. Update incident status");
        System.out.println("4. Subscribe an observer");
        System.out.println("5. Unsubscribe an observer");
        System.out.println("0. Exit");
    }

    private void createIncident() {
        String title = readLine("Incident title");
        String description = readLine("Incident description");
        String location = readLine("Location");
        IncidentPriority priority = readPriority();

        Incident incident = incidentManager.createIncident(title, description, location, priority);

        System.out.println("\nIncident created: #" + incident.getId());
        NotificationStrategy strategy = readStrategy();
        NotificationContext context = new NotificationContext(strategy);
        context.executeStrategy(incident);

        if (readYesNo("Subscribe the default three observers now?")) {
            for (IncidentObserver observer : observerOptions.values()) {
                incident.attach(observer);
            }
            System.out.println("Laboratory Technician, IT Support Staff, and Department Coordinator subscribed.");
        }
    }

    private void viewIncidents() {
        if (incidentManager.getAllIncidents().isEmpty()) {
            System.out.println("No incidents recorded.");
            return;
        }
        System.out.println("\nRecorded incidents:");
        for (Incident incident : incidentManager.getAllIncidents()) {
            System.out.println(incident);
            System.out.println("  Description: " + incident.getDescription());
        }
    }

    private void updateIncidentStatus() {
        Incident incident = readIncident();
        if (incident == null) {
            return;
        }
        System.out.println("Current status: " + incident.getStatus());
        System.out.println("1. Reported");
        System.out.println("2. In Progress");
        System.out.println("3. Resolved");
        int choice = readInt("Select a new status");
        IncidentStatus status = switch (choice) {
            case 1 -> IncidentStatus.REPORTED;
            case 2 -> IncidentStatus.IN_PROGRESS;
            case 3 -> IncidentStatus.RESOLVED;
            default -> null;
        };
        if (status == null) {
            System.out.println("Invalid status.");
            return;
        }
        if (status == incident.getStatus()) {
            System.out.println("The incident already has that status.");
            return;
        }
        incident.setStatus(status);
    }

    private void subscribeObserver() {
        Incident incident = readIncident();
        if (incident == null) {
            return;
        }
        printObserverOptions();
        int choice = readInt("Select an observer to subscribe");
        IncidentObserver observer = observerOptions.get(choice);
        if (observer == null) {
            System.out.println("Invalid observer.");
            return;
        }
        incident.attach(observer);
        System.out.println(getObserverName(choice) + " subscribed.");
    }

    private void unsubscribeObserver() {
        Incident incident = readIncident();
        if (incident == null) {
            return;
        }
        printObserverOptions();
        int choice = readInt("Select an observer to unsubscribe");
        IncidentObserver observer = observerOptions.get(choice);
        if (observer == null) {
            System.out.println("Invalid observer.");
            return;
        }
        incident.detach(observer);
        System.out.println(getObserverName(choice) + " unsubscribed.");
    }

    private Incident readIncident() {
        if (incidentManager.getAllIncidents().isEmpty()) {
            System.out.println("No incidents recorded.");
            return null;
        }
        int id = readInt("Incident ID");
        Incident incident = incidentManager.findById(id);
        if (incident == null) {
            System.out.println("Incident not found.");
        }
        return incident;
    }

    private IncidentPriority readPriority() {
        System.out.println("1. Low");
        System.out.println("2. Medium");
        System.out.println("3. High");
        int choice = readInt("Priority");
        return switch (choice) {
            case 1 -> IncidentPriority.LOW;
            case 2 -> IncidentPriority.MEDIUM;
            case 3 -> IncidentPriority.HIGH;
            default -> {
                System.out.println("Invalid priority. Medium selected.");
                yield IncidentPriority.MEDIUM;
            }
        };
    }

    private NotificationStrategy readStrategy() {
        System.out.println("\nSelect a notification strategy:");
        System.out.println("1. Email");
        System.out.println("2. SMS");
        System.out.println("3. In-App");
        int choice = readInt("Notification method");
        NotificationStrategy strategy = strategyOptions.get(choice);
        if (strategy == null) {
            System.out.println("Invalid method. Email selected.");
            return strategyOptions.get(1);
        }
        return strategy;
    }

    private void printObserverOptions() {
        System.out.println("1. Laboratory Technician");
        System.out.println("2. IT Support Staff");
        System.out.println("3. Department Coordinator");
    }

    private String getObserverName(int choice) {
        return switch (choice) {
            case 1 -> "Laboratory Technician";
            case 2 -> "IT Support Staff";
            case 3 -> "Department Coordinator";
            default -> "Unknown observer";
        };
    }

    private boolean readYesNo(String prompt) {
        String answer = readLine(prompt + " (yes/no)").trim().toLowerCase();
        return answer.equals("yes") || answer.equals("y");
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt + ": ");
        return scanner.nextLine().trim();
    }
}
