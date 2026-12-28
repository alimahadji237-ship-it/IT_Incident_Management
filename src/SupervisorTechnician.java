public class SupervisorTechnician extends Technician {

    public SupervisorTechnician(
            String idEmployee,
            String name,
            String speciality) {

        super(idEmployee, name, speciality);
    }

    public void closeIncident(Incident incident, History history) {

        if (!incident.getStatus().equals("resolved")) {
            System.out.println(
                "Cannot close: incident is not resolved."
            );
            return;
        }

        incident.updateStatus("closed");

        history.updateStatus("closed");

        System.out.println("Incident successfully closed.");
    }

    public void returnToProcessing(
            Incident incident, History history) {

        if (!incident.getStatus().equals("resolved")) {
            System.out.println(
                "Incident cannot return to processing."
            );
            return;
        }

        incident.updateStatus("in progress");
        history.updateStatus("in progress");

        System.out.println("Incident returned to processing.");
    }
}