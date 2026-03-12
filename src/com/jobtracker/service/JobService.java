package com.jobtracker.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;

import com.jobtracker.model.Job;
import com.jobtracker.util.FileStorage;

/*
 * JobService class contains all business logic.
 * 
 * It manages:
 * 1. Adding jobs
 * 2. Deleting jobs
 * 3. Updating status
 * 4. Searching
 * 5. Sorting
 * 6. Deadline checking
 */

public class JobService {

    // List to store all job objects
    private ArrayList<Job> jobList;

    // --------------------------------------
    // Constructor
    // --------------------------------------

    /*
     * When JobService object is created,
     * it loads previously saved jobs from file.
     */
    public JobService() {
        jobList = FileStorage.loadJobs();
    }


    // --------------------------------------
    // 1. Add Job
    // --------------------------------------

    public void addJob(Job job) {
        jobList.add(job);               // Add job to list
        FileStorage.saveJobs(jobList);  // Save updated list
        System.out.println("✅ Job added successfully.");
    }


    // --------------------------------------
    // 2. Delete Job
    // --------------------------------------

    public void deleteJob(int jobId) {

        boolean found = false;

        for (Job job : jobList) {
            if (job.getJobId() == jobId) {
                jobList.remove(job);
                FileStorage.saveJobs(jobList);
                System.out.println("✅ Job deleted successfully.");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("❌ Job ID not found.");
        }
    }


    // --------------------------------------
    // 3. Update Status
    // --------------------------------------

    public void updateStatus(int jobId, String newStatus) {

        boolean found = false;

        for (Job job : jobList) {
            if (job.getJobId() == jobId) {
                job.setStatus(newStatus);
                FileStorage.saveJobs(jobList);
                System.out.println("✅ Status updated successfully.");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("❌ Job ID not found.");
        }
    }


    // --------------------------------------
    // 4. Display All Jobs
    // --------------------------------------

    public void displayAllJobs() {

        if (jobList.isEmpty()) {
            System.out.println("⚠ No job applications found.");
            return;
        }

        for (Job job : jobList) {
            System.out.println(job);
        }
    }


    // --------------------------------------
    // 5. Search Job by Company
    // --------------------------------------

    public void searchByCompany(String companyName) {

        boolean found = false;

        for (Job job : jobList) {
            if (job.getCompanyName().equalsIgnoreCase(companyName)) {
                System.out.println(job);
                found = true;
            }
        }

        if (!found) {
            System.out.println("❌ No jobs found for this company.");
        }
    }


    // --------------------------------------
    // 6. Sort Jobs by Deadline
    // --------------------------------------

    public void sortByDeadline() {

        if (jobList.isEmpty()) {
            System.out.println("⚠ No jobs to sort.");
            return;
        }

        Collections.sort(jobList);   // Uses Comparable

        System.out.println("📅 Jobs sorted by deadline:");
        for (Job job : jobList) {
            System.out.println(job);
        }
    }


    // --------------------------------------
    // 7. Deadline Checker (Startup)
    // --------------------------------------

    public void checkDeadlines() {

        LocalDate today = LocalDate.now();
        boolean found = false;

        for (Job job : jobList) {

            // If deadline is today or already passed
            if (!job.getDeadline().isAfter(today)) {
                System.out.println("⏰ Deadline Alert: " + job);
                found = true;
            }
        }

        if (!found) {
            System.out.println("✅ No urgent deadlines.");
        }
    }
}