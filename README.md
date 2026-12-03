# CSC584-Individual-Assignment-2
Student Profile Management System

## Student Information
- Name: Farisha Aleeya
- Student ID: 2026119329
- Group: CS2404C

## 1. Project Overview
The Student Profile Management System is a web-based application
that allows users to create, view, search edit and delete student
profiles.

The system implements the Model-View-Controller (MVC) architecture
using JavaBean, JSP and Java Servlet. Student information is stored
and managed using Apache Derby Database.

## 2. Technologies Used
- NetBeans IDE 8.2
- GlassFish Server 4.1.1
- Java Servlet
- JavaBean
- JavaServer Pages (JSP)
- JDBC
- Apache Derby Database
- HTML
- CSS
- JavaScript

## 3. System Features
- Create new student profiles
- View student profiles
- Search profiles by Student ID or Name
- Edit existing student profiles
- Delete student profiles with confirmation
- Required field validation
- Home page and navigation

## 4. MVC Architecture
- Model: ProfileBean.java
- View: HTML and JSP pages
- Controller: Java Servlets

## 5. Database Configuration
Database Name: StudentProfilesDB
Schema: PROFILES
Table: PROFILE
Database URL:
jdbc:derby://localhost:1527/StudentProfilesDB
- The SQL script is in the database.sql file.

## 6. How to Run the Project
1. Download or clone repository.
2. Open the PersonalProfile project in NetBeans IDE 8.2.
3. Configure GlassFish Server 4.1.1.
4. Start the Java DB Server.
5. Create a database named StudentProfilesDB.
6. Execute the database.sql script.
7. Update the database username and password in the servlet files
   to your local database configuration.
8. Clean and Build the project.
9. Run the project.
