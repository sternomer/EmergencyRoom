import java.util.Date;

public class Patient {

    private String id;
    private String name;
    private int age;
    private Urgency urgency;
    private Date arrivalTime;

    public Patient(String id, String name, int age, Urgency urgency, Date arrivalTime) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.urgency = urgency;
        this.arrivalTime = arrivalTime;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public Urgency getUrgency() { return urgency; }
    public Date getArrivalTime() { return arrivalTime; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setUrgency(Urgency urgency) { this.urgency = urgency; }
}
