public class Employee {

    private String idEmployee;
    private String name;

    public Employee(String idEmployee, String name) {
        this.idEmployee = idEmployee;
        this.name = name;
    }

    public void reportIncident() {
        System.out.println(name + " reports an incident.");
    }

    public void consultIncidentStatus(Incident incident) {

        System.out.println("Incident ID: "
                + incident.getIdIncident());

        System.out.println("Current Status: "
                + incident.getStatus());
    }

    public String getName() {
        return name;
    }

    public String getIdEmployee() {
        return idEmployee;
    }
}