public class Incident {

    private String idIncident;
    private String type;
    private String description;
    private String priority;
    private String status;
    private Technician assignedTechnician;

    public Incident(String idIncident, String type,
                    String description, String priority) {

        if (idIncident == null ||
             idIncident.isBlank()

                || type == null || 
                type.isBlank()
                || description == null ||
                 description.isBlank()
                || priority == null ||
                 priority.isBlank()) {

            throw new IllegalArgumentException(
                "Missing incident information."
            );
        }

        if (!priority.equalsIgnoreCase("Low")
                && !priority.equalsIgnoreCase("Medium")
                && !priority.equalsIgnoreCase("Critical")) {

            throw new IllegalArgumentException(
                "Invalid priority."
            );
        }

        this.idIncident = idIncident;
        this.type = type;
        this.description = description;
        this.priority = priority;
        this.status = "created";
        this.assignedTechnician = null;
    }

    // Update incident status
    public void updateStatus(String newStatus) {

        if (newStatus == null || newStatus.isBlank()) {
            throw new IllegalArgumentException(
                "Status cannot be null or empty."
            );
        }

        newStatus = newStatus.trim().toLowerCase();

        boolean valid = false;

        if (status.equals("created")
                && newStatus.equals("in progress")) {
            valid = true;
        }

        if (status.equals("in progress")
                && newStatus.equals("resolved")) {
            valid = true;
        }

        if (status.equals("resolved")
                && (newStatus.equals("in progress")
                || newStatus.equals("closed"))) {
            valid = true;
        }

        if (!valid) {
            throw new IllegalStateException(
                "Invalid status transition: "
                + status + " -> " + newStatus
            );
        }

        this.status = newStatus;
    }

    // Assign incident to a technician
    public void assignTechnician(Technician technician) {

        if (technician == null) {
            throw new IllegalArgumentException(
                "Technician cannot be null."
            );
        }

        this.assignedTechnician = technician;
    }

    // Getters
    public String getStatus() {
        return status;
    }

    public String getIdIncident() {
        return idIncident;
    }

    public String getDescription() {
        return description;
    }

    public String getPriority() {
        return priority;
    }

    public String getType() {
        return type;
    }

    public Technician getAssignedTechnician() {
        return assignedTechnician;
    }
}