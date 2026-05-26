package com.day6project;

import com.day6project.dao.BugDAO;
import com.day6project.exceptions.EmptyTitleException;
import com.day6project.exceptions.InvalidSeverityException;
import com.day6project.models.*;
import com.day6project.services.*;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App {
    public static void logError(Exception e) {

        try (FileWriter writer = new FileWriter("error.log", true)) {

            writer.write(e.toString() + "\n");

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        IssueService service = new IssueService();

        BugDAO dao = new BugDAO();

        while (true) {

            System.out.println("\n===== Bug Tracker Menu =====");
            System.out.println("1. Add Bug");
            System.out.println("2. Add Task");
            System.out.println("3. View All Issues");
            System.out.println("4. Update Bug Status");
            System.out.println("5. Delete Bug");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter ID: ");
                        int bugId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();

                        System.out.print("Assigned To: ");
                        String assignedTo = sc.nextLine();

                        System.out.print("Severity: ");
                        String severity = sc.nextLine();

                        Bug bug = new Bug(
                                bugId,
                                title,
                                assignedTo,
                                severity);

                        service.addIssue(bug);

                        dao.insertBug(bug);

                        break;

                    case 2:

                        System.out.print("Enter ID: ");
                        int taskId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Title: ");
                        String taskTitle = sc.nextLine();

                        System.out.print("Assigned To: ");
                        String taskAssigned = sc.nextLine();

                        System.out.print("Estimated Hours: ");
                        int hours = sc.nextInt();

                        Task task = new Task(
                                taskId,
                                taskTitle,
                                taskAssigned,
                                hours);

                        service.addIssue(task);

                        break;

                    case 3:

                        service.displayAllIssues();

                        dao.getAllBugs();

                        break;

                    case 4:

                        System.out.print("Enter Bug ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Status: ");
                        String status = sc.nextLine();

                        dao.updateStatus(updateId, status);

                        break;

                    case 5:

                        System.out.print("Enter Bug ID: ");
                        int deleteId = sc.nextInt();

                        dao.deleteBug(deleteId);

                        break;

                    case 6:

                        System.out.println("Exiting...");
                        System.exit(0);

                    default:

                        System.out.println("Invalid choice");
                }

            } catch (InvalidSeverityException | EmptyTitleException e) {

                System.out.println("Error: " + e.getMessage());

                logError(e);

            } catch (Exception e) {

                System.out.println("Unexpected Error");

                logError(e);
            }
        }
    }
}
