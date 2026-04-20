import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
public class Main {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        TaskScheduler scheduler = new TaskScheduler();
        int choice = -1;

        do {
            
            System.out.println("\n=== Smart Task Scheduler ===");
            System.out.println("1. Add Task");
            System.out.println("2. View Next Task");
            System.out.println("3. Complete Next Task");
            System.out.println("4. Show All Tasks");
            System.out.println("5. Show Number of Tasks");
            System.out.println("0. Exit");

            choice = readMenuChoice(input);

            switch (choice) {
                case 1:
                    String name = readTaskName(input);
                    int priority = readPositiveInt(input, "Enter priority (higher number = higher priority): ");
                    LocalDate deadline = readDeadline(input);
                    int duration = readPositiveInt(input, "Enter duration in minutes: ");

                    scheduler.addTask(name, priority, deadline, duration);
                    break;

                case 2:
                    scheduler.viewNextTask();
                    break;

                case 3:
                    scheduler.completeNextTask();
                    break;

                case 4:
                    scheduler.showTasks();
                    break;

                case 5:
                    System.out.println("Total tasks: " + scheduler.getTaskCount());
                    break;

                case 0:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid menu choice. Please enter a number from 0 to 5.");
            }

        } while (choice != 0);

        return;
    }

    public static int readMenuChoice(Scanner input) {
        
        while (true) {
            
            try {
                System.out.print("Enter your choice: ");
                int choice = Integer.parseInt(input.nextLine());

                return choice;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    public static String readTaskName(Scanner input) {
        
        while (true) {
            
            try {
                System.out.print("Enter task name: ");
                String name = input.nextLine().trim();

                if (name.isEmpty()) {
                    throw new IllegalArgumentException("Task name cannot be empty.");
                }

                if (name.matches("\\d+")) {
                    throw new IllegalArgumentException("Task name cannot be only numbers.");
                }

                return name;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public static int readPositiveInt(Scanner input, String message) {
        
        while (true) {
            
            try {
                System.out.print(message);
                int value = Integer.parseInt(input.nextLine());

                if (value <= 0) {
                    throw new IllegalArgumentException("Value must be greater than 0.");
                }

                return value;
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter numbers only.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public static LocalDate readDeadline(Scanner input) {
        while (true) {
            try {
                System.out.print("Enter deadline (yyyy-mm-dd): ");
                LocalDate deadline = LocalDate.parse(input.nextLine().trim());

                if (deadline.getYear() < 2026) {
                    throw new IllegalArgumentException("Year must be 2026 or later.");
                }

                return deadline;
            } 
            catch (DateTimeParseException e) {
                System.out.println("Error: Invalid date format. Please use yyyy-mm-dd.");
            }
            catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

}