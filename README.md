# Hospital Management System (Java)

## Overview

This project is a console-based Hospital Management System developed using Java. The system is designed to simulate a real-world hospital workflow, including patient registration, emergency prioritization, and doctor assignment.

The main objective of this project is to demonstrate the integration of multiple data structures in a single application and show how they can be applied to solve real-world problems efficiently.

The system is menu-driven and user-friendly, allowing users to interact with it through simple numeric input.

---

## Objectives

* To apply core data structures in a practical system
* To simulate patient flow in a hospital environment
* To implement priority-based decision making
* To ensure system stability with proper input validation
* To demonstrate clean and modular programming design

---

## Features

* Add new patients into the system
* Store patient records using a Singly Linked List
* Enqueue patients into a Priority Queue based on severity level
* Prevent duplicate patients from being added into the queue
* Call the next patient based on highest severity
* Automatically assign doctors using Circular Linked List (rotation system)
* Search for patients using recursive function
* Store patient history using Stack (LIFO behavior)
* Store treatment records using Doubly Linked List
* Handle invalid input safely without crashing

---

## Data Structures Used

### 1. Singly Linked List (SLL)

Used to store all patients registered in the system.
Supports dynamic memory allocation and recursive search functionality.

### 2. Priority Queue

Used to manage patient queue based on severity level.
Patients with higher severity are given priority and treated first.

### 3. Circular Linked List (CLL)

Used to manage doctor rotation.
Each time a patient is called, the system assigns the next doctor in the list in a circular manner.

### 4. Stack

Used to store call history.
The most recently called patient appears first (Last-In-First-Out).

### 5. Doubly Linked List (DLL)

Used to store treatment records.
Allows traversal in both forward and backward directions.

---

## System Workflow

1. The user adds patients into the system
2. Patients are stored in the Singly Linked List
3. The user selects patients to be added into the queue
4. The system stores them in a Priority Queue based on severity
5. When calling a patient:

   * The highest priority patient is selected
   * A doctor is assigned using circular rotation
6. The patient is moved into history after being called

---

## How to Run the Program

### Step 1: Compile the program

javac HospitalSystem.java

### Step 2: Run the program

java HospitalSystem

---

## Main Menu

1. Add Patient
2. Enqueue Patient
3. Call Next Patient
4. Show All Patients
5. Search Patient
6. Show History
7. Show Doctors
8. Show Queue
9. Exit

---

## User Guide

### 1. Add Patient

* Select option 1 from the menu
* Enter the patient name
* Enter severity level (must be between 1 and 5)
* The system will assign a unique ID automatically
* The patient will be stored in the system

---

### 2. Enqueue Patient

* Select option 2
* Enter the patient ID
* If the ID does not exist:

  * The system will allow retry or return to menu
* If the patient is already in queue:

  * The system will prevent duplicate entry
* If valid:

  * Patient will be added to the priority queue

---

### 3. Call Next Patient

* Select option 3
* The system will:

  * Select the patient with highest severity
  * Display patient information
  * Assign a doctor automatically
  * Move patient to history

Doctor assignment follows a circular pattern:
Dr.A → Dr.B → Dr.C → Dr.A → ...

---

### 4. Show All Patients

* Select option 4
* Displays all registered patients in the system

---

### 5. Search Patient

* Select option 5
* Enter patient ID
* The system will search using recursion
* Displays patient if found, otherwise shows "Not found"

---

### 6. Show History

* Select option 6
* Displays previously called patients
* Uses stack (latest patient appears first)

---

### 7. Show Doctors

* Select option 7
* Displays doctor rotation order
* Demonstrates Circular Linked List behavior

---

### 8. Show Queue

* Select option 8
* Displays all patients currently waiting
* Sorted by priority (highest severity first)

---

## Input Validation

* Severity must be between 1 and 5 only
* Only numeric input is accepted for menu and ID
* Invalid input will not crash the system
* The system will prompt the user again for correct input

---

## Example Scenario

1. Add 3 patients with different severity levels
2. Enqueue all patients
3. Call next patient

Output example:

Calling: ID: 3 | Name: John | Severity: 5
Doctor: Dr.A

Calling: ID: 1 | Name: Mike | Severity: 4
Doctor: Dr.B

Calling: ID: 2 | Name: Anna | Severity: 2
Doctor: Dr.C

---

## Key Concepts Demonstrated

* Integration of multiple data structures
* Priority-based processing
* Circular resource allocation
* Recursive searching
* Safe input handling
* Real-world system simulation

---

## Limitations

* Console-based (no graphical interface)
* Data is not saved after program exit
* Single-user system

---

## Future Improvements

* Add graphical user interface (GUI)
* Store data in file or database
* Add more doctor details (specialization, schedule)
* Improve patient management features

---

## Author

Student Project
Java Data Structures Course
