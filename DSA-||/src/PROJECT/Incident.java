package PROJECT;
public class Incident {

    int id;
    String type;
    int severity;
    String status;

    public Incident(int id, String type, int severity, String status) {
        this.id = id;
        this.type = type;
        this.severity = severity;
        this.status = status;
    }

    @Override
    public String toString() {

        return "\n==================================" +
               "\nIncident ID      : " + id +
               "\nIncident Type    : " + type +
               "\nSeverity Level   : " + severity +
               "\nCurrent Status   : " + status +
               "\n==================================";
    }
}
