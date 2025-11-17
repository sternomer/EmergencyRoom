public class TreatmentRoom {

    private String id;
    private boolean isAvailable = true;
    private String currentPatientId;

    public TreatmentRoom(String id) {
        this.id = id;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void assignPatient(String patientId) {
        this.currentPatientId = patientId;
        this.isAvailable = false;
    }

    public void clearRoom() {
        this.currentPatientId = null;
        this.isAvailable = true;
    }

    public String getCurrentPatientId() {
        return currentPatientId;
    }

    public String getId() {
        return id;
    }
}
