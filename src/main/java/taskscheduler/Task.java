package taskscheduler;
import java.time.LocalDateTime;


public class Task implements Comparable<Task>{

    private static int idAssigner = 100;
    private final int id;
    private final String name;
    private final Priority priority;
    private final int estimatedDuration;
    private Status status;
    private final LocalDateTime creationTime;

    public Task(String name, Priority priority, int estimatedDuration) {
        this.id = ++idAssigner;
        this.name = name;
        this.priority = priority;
        this.estimatedDuration = estimatedDuration;
        this.status = Status.PENDING;
        this.creationTime = LocalDateTime.now();

    }

    public int getId() {
        return id;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Status getStatus() {
        return status;
    }

    public int getEstimatedDuration() {
        return estimatedDuration;
    }

    @Override
    public int compareTo(Task comparedTask) {
        int result = Integer.compare(this.priority.ordinal(), comparedTask.priority.ordinal());
        if (result == 0) {
            return this.creationTime.compareTo(comparedTask.creationTime);
        }
        return result;
    }

    @Override
    public String toString() {
        return "Task ID: " + this.id + ", Task Name: " + this.name + ", Status: " + this.status
                + ", Priority: " + this.priority + ". ";
    }

    static void resetIdAssigner() {
        idAssigner = 100;
    }
}
