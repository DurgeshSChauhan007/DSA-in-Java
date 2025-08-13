import java.util.ArrayList;
import java.util.Scanner;

public class ToDoList {
    public static void main(String[] arr) {

        // Create an ArrayList to show tasks
        ArrayList<String> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            // Display

            System.out.println("\nTo-Do List Manager");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. Display Tasks");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    // Add a task
                    System.out.print("Enter task: ");
                    String task = scanner.nextLine();
                    tasks.add(task);
                    System.out.println("Task added: " + task);
                    break;

                case 2:
                    // Remove a task
                    System.out.print("Enter task to remove: ");
                    String taskToRemove = scanner.nextLine();
                    if (tasks.remove(taskToRemove)) {
                        System.out.println("Task removed: " + taskToRemove);
                    }
                    else {
                        System.out.println("Task not found!");
                    }

                case 3:
                    // Display all tasks
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks in the list.");
                    }
                    else {
                        System.out.println("Tasks:");
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i + 1) + ". " + tasks.get(i));
                        }
                    }
                    break;

                case 4:
                    // Exit
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }
}
