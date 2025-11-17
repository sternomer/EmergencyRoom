import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<TreatmentRoom> rooms = new ArrayList<>();
        rooms.add(new TreatmentRoom("R1"));
        rooms.add(new TreatmentRoom("R2"));
        rooms.add(new TreatmentRoom("R3"));

        EmergencyRoomManager er = new EmergencyRoomManager(rooms);

        Patient p1 = new Patient("P1", "Avi", 30, Urgency.LOW, new Date());
        Patient p2 = new Patient("P2", "Dana", 25, Urgency.CRITICAL, new Date());
        Patient p3 = new Patient("P3", "Noa", 40, Urgency.HIGH, new Date());
        Patient p4 = new Patient("P4", "Gil", 55, Urgency.MEDIUM, new Date());
        Patient p5 = new Patient("P5", "Ruth", 80, Urgency.CRITICAL, new Date());

        if (p1.getUrgency() == Urgency.CRITICAL) {
            er.addToCriticalQueue(p1);
        } else {
            er.addToRegularQueue(p1);
        }

        if (p2.getUrgency() == Urgency.CRITICAL) {
            er.addToCriticalQueue(p2);
        } else {
            er.addToRegularQueue(p2);
        }

        if (p3.getUrgency() == Urgency.CRITICAL) {
            er.addToCriticalQueue(p3);
        } else {
            er.addToRegularQueue(p3);
        }

        if (p4.getUrgency() == Urgency.CRITICAL) {
            er.addToCriticalQueue(p4);
        } else {
            er.addToRegularQueue(p4);
        }

        if (p5.getUrgency() == Urgency.CRITICAL) {
            er.addToCriticalQueue(p5);
        } else {
            er.addToRegularQueue(p5);
        }

        er.processQueues();

        System.out.println(er.getRoomStatus());
        System.out.println(er.getQueueStatus());

        er.dischargePatient("P2");

        System.out.println(er.getRoomStatus());
        System.out.println(er.getQueueStatus());
    }
}
