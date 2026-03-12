# Smart Job Application Tracker System

A **console-based Java application** that helps individual students or job seekers track and manage their job applications.

This project allows users to store job application details, update status, track deadlines, and manage multiple applications in an organized way.

---

## Project Purpose

When students apply to multiple companies, they often forget:

- Which company they applied to
- What role they applied for
- Application status
- Important deadlines

This system helps users:

- Store job applications
- Track application status
- Search and sort job records
- Get deadline reminders

---

## Technologies Used

- Core Java
- Object-Oriented Programming (OOP)
- Java Collections (ArrayList)
- File Handling
- Object Serialization
- LocalDate (java.time package)
- Comparable & Comparator
- Exception Handling

---

## Features

- Add Job Application
- View All Applications
- Update Job Status
- Delete Job Application
- Search by Company
- Sort Applications
- Startup Deadline Checker
- Permanent Data Storage using Object Serialization

---

## Data Storage

The system stores job data using **Object Serialization**.

How it works:

1. Job applications are stored in an `ArrayList`
2. The entire list is saved into a file called: **job.dat**
3. When the program starts, the file is read and data is loaded into memory.

This prevents data loss when the program closes.

---

## Future Enhancements

- Database integration using MySQL
- JDBC connectivity
- JPA / Hibernate ORM support
- Spring Boot based REST APIs
- GUI or Web-based interface
- Email notifications for deadlines
- Multi-user system

---

## Author
Pulluru Ganesh Gurappan


