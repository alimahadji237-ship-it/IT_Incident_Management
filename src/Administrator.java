public class Administrator extends Employee {

    public Administrator(String idEmployee, String name) {
        super(idEmployee, name);
    }

    public void produceReports(Incident incident) {

        if (incident == null) {
            System.out.println("No incident available.");
            return;
        }

        System.out.println("===== INCIDENT REPORT =====");
        System.out.println("Incident ID: " + incident.getIdIncident());
        System.out.println("Type: " + incident.getType());
        System.out.println("Description: " + incident.getDescription());
        System.out.println("Priority: " + incident.getPriority());
        System.out.println("Status: " + incident.getStatus());

        if (incident.getAssignedTechnician() != null) {
            System.out.println("Technician: "
                    + incident.getAssignedTechnician().getName());
        }

        System.out.println("===========================");
    }
}