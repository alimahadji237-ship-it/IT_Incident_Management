IT Incident Management System
1. Project Description
The IT Incident Management System is a Java-based application designed to manage IT incidents within an organization.
The system allows administrators to create and assign incidents, technicians to process and resolve them, and supervisors to monitor incident management activities.
It also provides notifications and incident history tracking.
2. Project Objectives
Manage IT incidents efficiently.
Assign incidents to technicians.
Track incident status changes.
Allow technicians to resolve incidents.
Allow supervisors to monitor incident handling.
Maintain an incident history.
Provide notifications about incidents.
3. Technologies Used
Programming Language: Java
Programming Paradigm: Object-Oriented Programming (OOP)
Version Control: Git
Repository Hosting: GitHub
IDE: IntelliJ IDEA / Eclipse / Visual Studio Code
4. Project Structure
IT_Incident_Management/
│
├── src/
│   ├── Employee.java
│   ├── Technician.java
│   ├── SupervisorTechnician.java
│   ├── Administrator.java
│   ├── Incident.java
│   ├── History.java
│   ├── Notification.java
│   ├── Main.java
│   └── ClassDiagram.puml
│
└── README.md
5. Main Classes

6. Main Features
Incident creation.
Incident assignment.
Incident processing.
Incident transfer between technicians.
Incident resolution.
Incident closure.
Status tracking.
History recording.
Notifications.
Incident reports.
7. Incident Status Workflow
The incident follows these status transitions:
Created
In Progress
Resolved
Closed
A resolved incident can also return to In Progress when further work is required.
8. How to Run the Project
Requirements
Java Development Kit (JDK).
A terminal or Java IDE.
Compilation
Open a terminal and navigate to the project source directory:
cd src
Compile all Java files:
javac *.java
Execution
Run the Main class:
java Main
9. UML Class Diagram
The project includes a UML Class Diagram in the file:
src/ClassDiagram.puml
It describes the classes, attributes, methods, and relationships used in the system.
10. Version Control
The project is managed using Git and hosted on GitHub.
11. Author
Project: IT Incident Management System
Academic Project: Object-Oriented Programming (OOP)

This project was developed for educational purposes to demonstrate Java Object-Oriented Programming concepts.