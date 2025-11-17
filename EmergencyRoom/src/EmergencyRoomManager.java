import java.util.*;

public class EmergencyRoomManager {

    private List<TreatmentRoom> rooms = new ArrayList<>();
    private Queue<Patient> criticalQueue = new LinkedList<>();
    private Queue<Patient> regularQueue = new LinkedList<>();
    private StaffNotification notifier = new StaffNotification();

    public EmergencyRoomManager(List<TreatmentRoom> rooms) {
        this.rooms.addAll(rooms);
    }

    public void addRoom(TreatmentRoom room) {
        rooms.add(room);
    }

    public void addToCriticalQueue(Patient p) {
        criticalQueue.add(p);
    }

    public void addToRegularQueue(Patient p) {
        regularQueue.add(p);
    }

    public void processQueues() {
        while (true) {
            TreatmentRoom freeRoom = null;

            for (TreatmentRoom room : rooms) {
                if (room.isAvailable()) {
                    freeRoom = room;
                    break;
                }
            }

            if (freeRoom == null) break;

            Patient next = null;

            if (!criticalQueue.isEmpty()) {
                next = criticalQueue.poll();
                notifier.notifyCritical(next);
            } else if (!regularQueue.isEmpty()) {
                next = regularQueue.poll();
            } else {
                break;
            }

            freeRoom.assignPatient(next.getId());

            System.out.println(
                    "Assigned " + next.getName() +
                            " (Urgency: " + next.getUrgency() +
                            ") to room " + freeRoom.getId()
            );
        }
    }

    public void dischargePatient(String patientId) {
        for (TreatmentRoom room : rooms) {
            String current = room.getCurrentPatientId();

            if (current != null && current.equals(patientId)) {
                room.clearRoom();
                notifier.notifyRoomFreed(room);
                processQueues();
                return;
            }
        }

        throw new RuntimeException("Patient " + patientId + " not found.");
    }

    public Map<String, Integer> getQueueStatus() {
        return Map.of(
                "critical", criticalQueue.size(),
                "regular", regularQueue.size()
        );
    }

    public Map<String, Integer> getRoomStatus() {
        int free = 0;

        for (TreatmentRoom room : rooms) {
            if (room.isAvailable()) free++;
        }

        return Map.of(
                "freeRooms", free,
                "occupiedRooms", rooms.size() - free
        );
    }
}
