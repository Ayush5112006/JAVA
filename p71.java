import java.util.ArrayList;
import java.util.Scanner;

public class p71 {
    private static ArrayList<String> tasks = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);
    public static void addTask() {
        System.out.print("Enter the new task: ");
        sc.nextLine(); 
        String task = sc.nextLine();
        tasks.add(task);
        System.out.println("Task added successfully!\n");
    }
    public static void displayTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.\n");
        } else {
            System.out.println("Your Tasks:");
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
            System.out.println();
        }
    }
    public static void editTask() {
        displayTasks();
        if (tasks.isEmpty()) return;

        System.out.print("Enter task number to edit: ");
        int taskNo = sc.nextInt();
        sc.nextLine(); 
        if (taskNo > 0 && taskNo <= tasks.size()) {
            System.out.print("Enter the new task description: ");
            String newTask = sc.nextLine();
            tasks.set(taskNo - 1, newTask);
            System.out.println("Task updated successfully!\n");
        } else {
            System.out.println("Invalid task number!\n");
        }
    }
    public static void deleteTask() {
        displayTasks();
        if (tasks.isEmpty()) return;

        System.out.print("Enter task number to delete: ");
        int taskNo = sc.nextInt();
        if (taskNo > 0 && taskNo <= tasks.size()) {
            tasks.remove(taskNo - 1);
            System.out.println("Task deleted successfully!\n");
        } else {
            System.out.println("Invalid task number!\n");
        }
    }
    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("Menu:");
            System.out.println("1. Add a new task");
            System.out.println("2. Display all tasks");
            System.out.println("3. Edit an existing task");
            System.out.println("4. Delete a task");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    displayTasks();
                    break;
                case 3:
                    editTask();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    System.out.println("Exit");
                    System.out.println("24DCS139 Ayush Thummar");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.\n");
            }
        } while (choice != 5);
    }
}
