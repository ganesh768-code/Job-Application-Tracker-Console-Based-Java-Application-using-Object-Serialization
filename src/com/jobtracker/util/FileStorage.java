package com.jobtracker.util;


import java.io.*;
import java.util.ArrayList;

import com.jobtracker.model.Job;

/*
 * FileStorage class handles:
 * 1. Saving job list to file
 * 2. Loading job list from file
 * 
 * We use ObjectOutputStream and ObjectInputStream
 * to store ArrayList<Job> into file.
 */

public class FileStorage {

    // File name where data will be stored
    private static final String FILE_NAME = "jobs.dat";


    // ---------------------------------------
    // Method 1: Save Jobs to File
    // ---------------------------------------

    /*
     * This method takes ArrayList<Job>
     * and saves it into jobs.dat file
     */
    public static void saveJobs(ArrayList<Job> jobList) {

        try {
            // Create FileOutputStream
            FileOutputStream fos = new FileOutputStream(FILE_NAME);

            // Create ObjectOutputStream
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            // Write entire job list object into file
            oos.writeObject(jobList);

            // Close streams
            oos.close();
            fos.close();

            System.out.println("✅ Jobs saved successfully.");

        } catch (IOException e) {
            System.out.println("❌ Error while saving jobs.");
            e.printStackTrace();
        }
    }


    // ---------------------------------------
    // Method 2: Load Jobs from File
    // ---------------------------------------

    /*
     * This method reads job list from file
     * and returns ArrayList<Job>
     */
    @SuppressWarnings("unchecked")
    public static ArrayList<Job> loadJobs() {

        ArrayList<Job> jobList = new ArrayList<>();

        try {
            // Create FileInputStream
            FileInputStream fis = new FileInputStream(FILE_NAME);

            // Create ObjectInputStream
            ObjectInputStream ois = new ObjectInputStream(fis);

            // Read object from file
            jobList = (ArrayList<Job>) ois.readObject();

            // Close streams
            ois.close();
            fis.close();

            System.out.println("✅ Jobs loaded successfully.");

        } 
        catch (FileNotFoundException e) {
            // If file doesn't exist (first time run)
            System.out.println("⚠ No previous data found. Starting fresh.");
        } 
        catch (IOException | ClassNotFoundException e) {
            System.out.println("❌ Error while loading jobs.");
            e.printStackTrace();
        }

        return jobList;
    }
}