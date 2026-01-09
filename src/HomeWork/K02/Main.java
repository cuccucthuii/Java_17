package HomeWork.K02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManagement tm = new TaskManagement();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. Add task");
            System.out.println("2. List tasks");
            System.out.println("3. Update task status");
            System.out.println("4. Delete task");
            System.out.println("5. Search task");
            System.out.println("6. Task statistics");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid number");
                continue;
            }

            switch (choice) {
                case 1:
                    handleAddTask(sc);
                    break;
                case 2:
                    handleListTasks(tm);
                    break;

                case 3:
                    handleUpdateTaskStatus(sc, tm);
                    break;

                case 4:
                    handleDeleteTask(sc, tm);
                    break;

                case 5:
                    handleSearchTask(sc, tm);
                    break;

                case 6:
                    handleTaskStatistics(tm);
                    break;

                case 0:
                    System.out.println("Exit program");
                    return;

                default:
                    System.out.println("Wrong choice");
            }
        }
    }

    public static void handleAddTask(Scanner sc) {
        Task task = new Task();
        System.out.print("Task name: ");
        String name = sc.nextLine();
        if (name.trim().isEmpty()) {
            System.out.println("Name is empty");
            return;
        }

        System.out.print("Status (done/not_done): ");
        String status = sc.nextLine();

        if (status.trim().isEmpty()) {
            System.out.println("Status is empty");
            return;
        }
        task.setTaskName(name);
        task.setStatus(status);
        boolean result = TaskManagement.addTask(task);
        if (result) {
            System.out.println("Task added successfully");
        }else{
            System.out.println("Task could not be added");
        }

    }

    public static void handleListTasks(TaskManagement tm) {
        tm.listTasks();
    }

    public static void handleUpdateTaskStatus(Scanner sc, TaskManagement tm) {
        try {
            System.out.print("Task ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("New status: ");
            String status = sc.nextLine();

            tm.updateTaskStatus(id, status);
        } catch (Exception e) {
            System.out.println("Invalid input");
        }
    }

    public static void handleDeleteTask(Scanner sc, TaskManagement tm) {
        try {
            System.out.print("Task ID: ");
            int id = Integer.parseInt(sc.nextLine());
            tm.deleteTask(id);
        } catch (Exception e) {
            System.out.println("Invalid ID");
        }
    }

    public static void handleSearchTask(Scanner sc, TaskManagement tm) {
        System.out.print("Search name: ");
        String name = sc.nextLine();
        tm.searchTaskByName(name);
    }

    public static void handleTaskStatistics(TaskManagement tm) {
        tm.taskStatistics();
    }
}
