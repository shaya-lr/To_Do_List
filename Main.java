// Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ToDoListManager manager = new ToDoListManager();

        while (true) {
            System.out.println("\n==== TO-DO LIST MENU ====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter task title: ");
                    String title = sc.nextLine();
                    manager.addTask(title);
                }
                case 2 -> manager.viewTasks();
                case 3 -> {
                    manager.viewTasks();
                    System.out.print("Enter task number to mark completed: ");
                    int completeIndex = sc.nextInt() - 1;
                    manager.markTaskCompleted(completeIndex);
                }
                case 4 -> {
                    manager.viewTasks();
                    System.out.print("Enter task number to delete: ");
                    int deleteIndex = sc.nextInt() - 1;
                    manager.deleteTask(deleteIndex);
                }
                case 5 -> {
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
