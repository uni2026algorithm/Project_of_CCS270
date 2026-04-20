import java.time.LocalDate;
public class Task {
    
    private String name;
    private int priority;
    private LocalDate deadline;
    private int duration;

    public Task(String name, int priority, LocalDate deadline, int duration) {
        
        this.name = name;
        this.priority = priority;
        this.deadline = deadline;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public int getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return "Task Name: " + name +
               ", Priority: " + priority +
               ", Deadline: " + deadline +
               ", Duration: " + duration;
    }
}