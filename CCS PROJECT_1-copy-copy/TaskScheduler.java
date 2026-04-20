import java.time.LocalDate;
public class TaskScheduler {
    
    private TaskHeap taskHeap;

    public TaskScheduler() {
        taskHeap = new TaskHeap();
    }

    public void addTask(String name, int priority, LocalDate deadline, int duration) {
        
        Task task = new Task(name, priority, deadline, duration);
        taskHeap.insert(task);
        System.out.println("Task added successfully.");
    }

    public void viewNextTask() {
        
        Task nextTask = taskHeap.peek();
        
        if (nextTask == null) {
            System.out.println("No tasks available.");
        } else {
            System.out.println("Next task: " + nextTask);
        }
    }

    public void completeNextTask() {
        
        Task completedTask = taskHeap.remove();
        
        if (completedTask == null) {
            System.out.println("No tasks to complete.");
        } else {
            System.out.println("Completed task: " + completedTask);
        }
    }

    public void showTasks() {
        taskHeap.showAllTasks();
    }

    public int getTaskCount() {
        return taskHeap.size();
    }
}