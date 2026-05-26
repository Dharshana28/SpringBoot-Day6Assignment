package com.day6assesment;

import com.day6assesment.dao.BugDAO;
import com.day6assesment.exceptions.EmptyTitleException;
import com.day6assesment.exceptions.InvalidSeverityException;
import com.day6assesment.models.Bug;
import com.day6assesment.models.Task;
import com.day6assesment.services.IssueService;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        IssueService service = new IssueService();
        BugDAO dao = new BugDAO();

        while (true) {

            System.out.println("\n===== Bug Tracker Menu =====");
            System.out.println("1. Add Bug");
            System.out.println("2. Add Task");
            System.out.println("3. View All Issues (DB)");
            System.out.println("4. Update Bug Status");
            System.out.println("5. Delete Bug");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1: {
                        System.out.print("Title: ");
                        String title = sc.nextLine();

                        System.out.print("Assigned To: ");
                        String assignedTo = sc.nextLine();

                        System.out.print("Severity (Low/Medium/High): ");
                        String severity = sc.nextLine();

                        Bug bug = new Bug(0, title, assignedTo, severity);

                        service.addIssue(bug);
                        dao.insertBug(bug);

                        System.out.println("Bug added successfully!");
                        break;
                    }

                    case 2: {
                        System.out.print("Title: ");
                        String title = sc.nextLine();

                        System.out.print("Assigned To: ");
                        String assignedTo = sc.nextLine();

                        System.out.print("Estimated Hours: ");
                        int hours = sc.nextInt();

                        Task task = new Task(0, title, assignedTo, hours);

                        service.addIssue(task);

                        System.out.println("Task added successfully!");
                        break;
                    }

                    case 3: {
                        dao.getAllBugs();
                        break;
                    }

                    case 4: {
                        System.out.print("Bug ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("New Status: ");
                        String status = sc.nextLine();

                        dao.updateStatus(id, status);
                        break;
                    }

                    case 5: {
                        System.out.print("Bug ID: ");
                        int id = sc.nextInt();

                        dao.deleteBug(id);
                        break;
                    }

                    case 6: {
                        System.out.println("Exiting... Goodbye!");
                        sc.close();
                        return;
                    }

                    default:
                        System.out.println("Invalid choice!");

                }

            } catch (EmptyTitleException | InvalidSeverityException e) {

                System.out.println("Validation Error: " + e.getMessage());

                try {
                    java.io.FileWriter fw =
                            new java.io.FileWriter("error.log", true);

                    fw.write(e.getMessage() + "\n");
                    fw.close();

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        }
    }
}