public class StaffNotification {

    public void notifyCritical(Patient patient) {
        System.out.println("[ALERT] CRITICAL patient arrived: " + patient.getName());
    }

    public void notifyRoomFreed(TreatmentRoom room) {
        System.out.println("[INFO] Room " + room.getId() + " is now available.");
    }
}
