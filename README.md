# LearnTrack - Student & Course Management System

## Project Description

LearnTrack is a console-based Student & Course Management System developed using Core Java.

The system allows administrators to:

* Manage Students
* Manage Courses
* Manage Enrollments

The project demonstrates Core Java concepts such as OOP, Inheritance, Encapsulation, Collections, Static Members, Exception Handling, and Menu-Driven Programming.

---

## Features

### Student Management

* Add Student
* View All Students
* Search Student by ID
* Deactivate Student

### Course Management

* Add Course
* View All Courses
* Search Course by ID
* Activate/Deactivate Course

### Enrollment Management

* Enroll Student in Course
* View All Enrollments
* Mark Enrollment as Completed
* Mark Enrollment as Cancelled

---

## Technologies Used

* Java
* IntelliJ IDEA
* ArrayList Collection Framework

---

## Project Structure

com.airtribe.learntrack

* entity

    * Person
    * Student
    * Course
    * Enrollment

* service

    * StudentService
    * CourseService
    * EnrollmentService

* util

    * IdGenerator

* exception

    * EntityNotFoundException

* ui

    * Main

---

## Class Diagram

Person
|
|-- Student

StudentService ------ Student

CourseService ------- Course

EnrollmentService --- Enrollment

IdGenerator

---

## How to Run

1. Open project in IntelliJ IDEA.
2. Run Main.java.
3. Use the console menu.
4. Perform Student, Course and Enrollment operations.

---

## Concepts Demonstrated

* Classes and Objects
* Constructors
* Constructor Overloading
* Encapsulation
* Inheritance
* Method Overriding
* Static Variables and Methods
* ArrayList
* Exception Handling
* Menu Driven Application


Project submitted for Airtribe assignment review.