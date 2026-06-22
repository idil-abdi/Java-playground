package org.example;

import java.util.Scanner;

public class TaskManager {
    private final String[] tasks = new String[100];
    private int taskCount = 0;
    private final Scanner scan = new Scanner(System.in);

    public void run() {
        int choice;

        do {
            showMenu();

            choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    updateTask();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 4);

        scan.close();
    }

    private void showMenu() {
        System.out.println("===== TASK MANAGER =====");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Update Task");
        System.out.println("4. Delete Task");
        System.out.println("5. Exit");
        System.out.print("Choose: ");
    }

    private void addTask() {
        if (taskCount >= tasks.length) {
            System.out.println("Task list is full!");
            return;
        }

        System.out.println("Enter Task: ");
        String task = scan.nextLine();

        tasks[taskCount] = task;
        taskCount++;

        System.out.println("Task added.");
    }

    private void viewTasks() {
        if (taskCount == 0) {
            System.out.println("No tasks found");
            return;
        }

        System.out.println("\nYour tasks:");

        for (int i = 0; i < taskCount; i++) {
            System.out.println((i + 1) + ". " + tasks[i]);
        }
    }

    private void deleteTask() {
        if (taskCount == 0) {
            System.out.println("No tasks to delete.");
            return;
        }

        viewTasks();

        System.out.println("Enter task number to delete: ");
        int index = scan.nextInt();
        scan.nextLine(); //clear buffer

        if(index < 1 || index > taskCount) {
            System.out.println("Invalid task number.");
            return;
        }

        for (int i = index - 1; i < taskCount - 1; i++) {
            tasks[i] = tasks[i + 1];
        }

        taskCount--;
        System.out.println("Task deleted.");
    }

    private void updateTask() {
        if (taskCount == 0) {
            System.out.println("No task to update.");
            return;
        }

        viewTasks();

        System.out.println("Enter task number to update: ");
        int index = scan.nextInt();
        scan.nextLine(); //clear buffer

        if (index < 1 || index > taskCount) {
            System.out.println("Invalid task number.");
            return;
        }

        System.out.print("Enter new task: ");
        String newTask = scan.nextLine();

        tasks[index - 1] = newTask;

        System.out.println("Task updated successfully.");
    }
}
