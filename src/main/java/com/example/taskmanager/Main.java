package com.example.taskmanager;

import com.example.taskmanager.service.TaskService;
import com.example.taskmanager.model.Task;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaskService service = new TaskService();

        while (true) {
            System.out.println("\n===== Task Manager =====");
            System.out.println("1. Add Task");
            System.out.println("2. Mark Task Completed");
            System.out.println("3. Show All Tasks");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter task title: ");
                    String title = sc.nextLine();
                    service.addTask(title);
                    break;

                case 2:
                    System.out.print("Enter task ID: ");
                    int id = sc.nextInt();
                    service.completeTask(id);
                    break;

                case 3:
                    for (Task t : service.getAllTasks()) {
                        System.out.println(t);
                    }
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
