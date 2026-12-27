# AscentLabs_Java_Task3

# Campus Club Manager

A Java-based Campus Club Management System developed as part of my internship task at **Ascent Labs**.

## About the Project

Campus Club Manager is a console-based application that demonstrates Object-Oriented Programming concepts in Java.

The application manages different types of club members, including Presidents, Treasurers, and Volunteers. Each member has different responsibilities and permissions based on their role.

All members are managed through a single `ArrayList<Member>`, demonstrating inheritance and runtime polymorphism.

## Features

- Add new club members.
- Remove existing members using their ID.
- Display a complete list of club members.
- Assign different responsibilities to different roles.
- Implement role-based permission checks.
- Prevent duplicate member IDs.
- Display updated member information after modifications.

## OOP Concepts Used

| Concept | Implementation |
|---|---|
| Abstraction | Abstract `Member` class |
| Inheritance | President, Treasurer and Volunteer extend Member |
| Encapsulation | Private fields and public getters |
| Polymorphism | Overridden methods for role-specific behaviour |
| Collections | ArrayList to store all members |

## Project Structure

```text
CampusClubManager/
│
├── src/
│   ├── Member.java
│   ├── President.java
│   ├── Treasurer.java
│   ├── Volunteer.java
│   ├── ClubManager.java
│   └── Main.java
│
├── README.md
└── reflection.md
```

## Technologies Used

- Java
- Object-Oriented Programming
- Java Collections Framework
- JDK

## How to Run

### Prerequisites

- Java JDK installed.
- Terminal or command prompt.

### 1. Clone the repository

```bash
git clone YOUR_REPOSITORY_URL
```

### 2. Navigate to the project directory

```bash
cd CampusClubManager
```

### 3. Compile the project

```bash
javac -d out src/Member.java src/President.java src/Treasurer.java src/Volunteer.java src/ClubManager.java src/Main.java
```

### 4. Run the application

```bash
java -cp out Main
```

## Sample Output

```text
ADDING CLUB MEMBERS
Shivang Shukla added successfully.
Rahul Sharma added successfully.
Aarav Patel added successfully.
Priya Singh added successfully.

========== PERMISSION CHECKS ==========
Shivang Shukla is authorized to perform APPROVE_BUDGET.
Rahul Sharma is authorized to perform MANAGE_FUNDS.
Aarav Patel is NOT authorized to perform APPROVE_BUDGET.

========== REMOVE MEMBER ==========
Priya Singh removed successfully.

========== ADD NEW MEMBER ==========
Neha Verma added successfully.
```

## Future Improvements

- Store member information permanently using a database.
- Add a graphical user interface.
- Introduce more club roles and permissions.
- Implement login and authentication.
- Generate club activity and financial reports.

## Author

**Shivang Shukla**

Computer Engineering Student

Developed as part of the Ascent Labs Internship Program.
