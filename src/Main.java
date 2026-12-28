public class Main {

    public static void main(String[] args) {

        // 1. Create Employees
        Employee employee =
                new Employee("E01", "Ali");

        // 2. Create Technicians
        Technician technician =
                new Technician("T01", "Ahmed", "Network");

        Technician technician2 =
                new Technician("T02", "Karim", "Hardware");

        // 3. Create Supervisor
        SupervisorTechnician supervisor =
                new SupervisorTechnician(
                        "S01", "Sara", "Network");

        // 4. Create Administrator
        Administrator admin =
                new Administrator("A01", "Amine");

        // 5. Create Incident
        Incident incident = new Incident(
                "I01",
                "Network",
                "Internet connection problem",
                "Critical"
        );

        // 6. Create History
        History history = new History();

        System.out.println("================================");
        System.out.println(" IT INCIDENT MANAGEMENT SYSTEM ");
        System.out.println("================================");

        // STEP 1: CREATION
        System.out.println("\n--- STEP 1: CREATION ---");

        employee.reportIncident();

        history.addEntry("Incident created");

        Notification n1 =
                new Notification("New incident created");

        n1.send();

        // STEP 2: ASSIGN TECHNICIAN
        System.out.println("\n--- STEP 2: ASSIGNMENT ---");

        incident.assignTechnician(technician);

        System.out.println(
                "Incident assigned to "
                + technician.getName()
        );

        // STEP 3: PROCESSING
        System.out.println("\n--- STEP 3: PROCESSING ---");

        technician.processIncident();

        incident.updateStatus("in progress");

        history.updateStatus(incident.getStatus());
        Notification nProcessing =
        new Notification("Incident is being processed");

nProcessing.send();

        // STEP 4: TRANSFER
        System.out.println("\n--- STEP 4: TRANSFER ---");

        technician.transferIncident(
                incident, technician2
        );

        history.addEntry(
                "Incident transferred to Karim"
        );

        Notification n2 =
                new Notification("Incident transferred");

        n2.send();

        // STEP 5: RESOLUTION
        System.out.println("\n--- STEP 5: RESOLUTION ---");

        technician2.processIncident();

        incident.updateStatus("resolved");

        history.updateStatus(incident.getStatus());

        // STEP 6: RETURN TO PROCESSING
        System.out.println(
                "\n--- STEP 6: RETURN TO PROCESSING ---"
        );

        supervisor.returnToProcessing(
                incident, history
        );

        // STEP 7: FINAL RESOLUTION
        System.out.println(
                "\n--- STEP 7: FINAL RESOLUTION ---"
        );

        technician2.processIncident();

        incident.updateStatus("resolved");

        history.updateStatus(incident.getStatus());

        // STEP 8: CLOSURE
        System.out.println("\n--- STEP 8: CLOSURE ---");

        supervisor.closeIncident(
                incident, history
        );

        Notification n3 =
                new Notification("Incident closed");

        n3.send();

        // STEP 9: ADMINISTRATION
        System.out.println(
                "\n--- STEP 9: ADMINISTRATION ---"
        );

      admin.produceReports(incident); 

        // STEP 10: CONSULT STATUS
        System.out.println(
                "\n--- STEP 10: CONSULT STATUS ---"
        );

        employee.consultIncidentStatus(incident);

        // STEP 11: HISTORY
        System.out.println("\n--- STEP 11: HISTORY ---");

        history.displayHistory();

        // FINAL RESULT
        System.out.println("\n================================");

        System.out.println(
                "Assigned technician: "
                + incident.getAssignedTechnician().getName()
        );

        System.out.println(
                "Final status: " + incident.getStatus()
        );
        System.out.println("================================");
    }
}