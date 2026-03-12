package com.jobtracker.model;

import java.io.Serializable;
import java.time.LocalDate;

/*
 * Job class represents one job application.
 * 
 * We implement:
 * 1. Serializable → So we can save objects into file
 * 2. Comparable → So we can sort jobs by deadline
 */

public class Job implements Serializable, Comparable<Job> {

    // Recommended for Serializable class
    private static final long serialVersionUID = 1L;

    // -------------------------
    // Instance Variables
    // -------------------------

    private int jobId;                 // Unique ID for each job
    private String companyName;        // Company name
    private String jobRole;            // Role applied for
    private String status;             // Applied / Interview / Rejected / Selected
    private LocalDate deadline;        // Application deadline


    // -------------------------
    // Constructor
    // -------------------------

    /*
     * Constructor initializes job object
     */
    public Job(int jobId, String companyName, String jobRole, 
               String status, LocalDate deadline) {

        this.jobId = jobId;
        this.companyName = companyName;
        this.jobRole = jobRole;
        this.status = status;
        this.deadline = deadline;
    }


    // -------------------------
    // Getters
    // -------------------------

    public int getJobId() {
        return jobId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getJobRole() {
        return jobRole;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getDeadline() {
        return deadline;
    }


    // -------------------------
    // Setter (only for status update)
    // -------------------------

    public void setStatus(String status) {
        this.status = status;
    }


    // -------------------------
    // toString() Method
    // -------------------------

    /*
     * This method prints job details in readable format
     */
    @Override
    public String toString() {
        return "Job ID: " + jobId +
               ", Company: " + companyName +
               ", Role: " + jobRole +
               ", Status: " + status +
               ", Deadline: " + deadline;
    }


    // -------------------------
    // Comparable Method
    // -------------------------

    /*
     * This method allows sorting by deadline
     * Earlier deadline comes first
     */
    @Override
    public int compareTo(Job otherJob) {
        return this.deadline.compareTo(otherJob.deadline);
    }
}