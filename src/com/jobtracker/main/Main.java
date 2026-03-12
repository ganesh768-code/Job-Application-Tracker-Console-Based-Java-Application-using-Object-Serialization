package com.jobtracker.main;

import java.time.LocalDate;
import java.util.Scanner;

import com.jobtracker.model.Job;
import com.jobtracker.service.JobService;

/*
 * Main class:
 * 
 * This class provides console-based user interface.
 * It displays menu and calls JobService methods.
 */

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Create JobService object
        JobService service = new JobService();

        // Check deadlines when program starts
        System.out.println("===== Deadline Check =====");
        service.checkDeadlines();

        int choice;

        do {
            System.out.println("\n===== Smart Job Application Tracker =====");
            System.out.println("1. Add Job");
            System.out.println("2. Delete Job");
            System.out.println("3. Update Job Status");
            System.out.println("4. Display All Jobs");
            System.out.println("5. Search by Company");
            System.out.println("6. Sort by Deadline");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {

                // ----------------------------------
                // 1. Add Job
                // ----------------------------------
                case 1:

                    System.out.print("Enter Job ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Company Name: ");
                    String company = scanner.nextLine();

                    System.out.print("Enter Job Role: ");
                    String role = scanner.nextLine();

                    System.out.print("Enter Status (Applied/Interview/etc): ");
                    String status = scanner.nextLine();

                    System.out.print("Enter Deadline (YYYY-MM-DD): ");
                    String dateInput = scanner.nextLine();

                    LocalDate deadline = LocalDate.parse(dateInput);

                    Job job = new Job(id, company, role, status, deadline);

                    service.addJob(job);
                    break;

                // ----------------------------------
                // 2. Delete Job
                // ----------------------------------
                case 2:

                    System.out.print("Enter Job ID to delete: ");
                    int deleteId = scanner.nextInt();

                    service.deleteJob(deleteId);
                    break;

                // ----------------------------------
                // 3. Update Status
                // ----------------------------------
                case 3:

                    System.out.print("Enter Job ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter new status: ");
                    String newStatus = scanner.nextLine();

                    service.updateStatus(updateId, newStatus);
                    break;

                // ----------------------------------
                // 4. Display All Jobs
                // ----------------------------------
                case 4:
                    service.displayAllJobs();
                    break;

                // ----------------------------------
                // 5. Search by Company
                // ----------------------------------
                case 5:

                    System.out.print("Enter Company Name to search: ");
                    String searchCompany = scanner.nextLine();

                    service.searchByCompany(searchCompany);
                    break;

                // ----------------------------------
                // 6. Sort by Deadline
                // ----------------------------------
                case 6:
                    service.sortByDeadline();
                    break;

                // ----------------------------------
                // 7. Exit
                // ----------------------------------
                case 7:
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 7);

        scanner.close();
    }
}