public class Technician extends Employee {

    private String speciality;

    public Technician(String idEmployee, String name,
                      String speciality) {

        super(idEmployee, name);
        this.speciality = speciality;
    }

    // Process an incident
    public void processIncident() {

        System.out.println(
            getName() + " is processing an incident."
        );
    }

    // Basic transfer
    public void transferIncident() {

        System.out.println(
            "Incident transferred to another technician."
        );
    }

    // Transfer incident to another technician
    public void transferIncident(Incident incident,
                                 Technician newTechnician) {

        if (incident == null || newTechnician == null) {

            throw new IllegalArgumentException(
                "Incident and technician cannot be null."
            );
        }

        incident.assignTechnician(newTechnician);

        System.out.println(
            "Incident " + incident.getIdIncident()
            + " transferred from " + getName()
            + " to " + newTechnician.getName()
        );
    }

    // Get speciality
    public String getSpeciality() {

        return speciality;
    }
}