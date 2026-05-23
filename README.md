# MotorPH Employee Application

## Overview

The MotorPH Employee Application is a Java Swing-based employee management system developed using Apache NetBeans IDE.

The project focuses on GUI development, user authentication, dashboard navigation, and modular application structure following object-oriented programming principles.

The application is designed to simulate a simplified employee portal system that may later support attendance tracking, payroll processing, and employee record management.

---

# Current Milestone Focus

This milestone focuses on:

- GUI Development
- User Interface Refinement
- Input Validation
- Modular Class Design
- User Authentication
- Dashboard Navigation

---

# Core Classes

## MotorPHEmployeeApp

Main application class of the project.

Responsibilities:

- Initializes the application
- Handles application startup
- Serves as the overall project structure

---

## UserLogin

Handles authentication logic.

Responsibilities:

- Verifies username and password
- Controls access to the system
- Returns user role after successful login

Key Method:

```java
authenticate(String username, String password)
```

---

## LoginForm2

GUI login form of the application.

Responsibilities:

- Displays login window
- Accepts username and password
- Validates empty input fields
- Displays error and success messages
- Redirects users to Employee Dashboard

Features:

- Username field
- Password field
- Show Password checkbox
- Login button
- Validation messages

---

## EmployeeDashboard

GUI dashboard displayed after successful login.

Responsibilities:

- Displays employee portal
- Shows employee navigation options
- Provides logout functionality

Current Dashboard Options:

- Employee Details
- Attendance Record
- Payroll Summary
- Logout

---

# Planned Classes

The following classes are planned for future implementation:

---

## Attendance

Responsibilities:

- Store attendance records
- Compute worked hours
- Handle time-in and time-out data

Possible Methods:

```java
computeWorkedHours()
validateAttendance()
```

---

## SalaryComputation

Responsibilities:

- Calculate gross salary
- Calculate net salary
- Process payroll computations

Possible Methods:

```java
calculateGrossSalary()
calculateNetSalary()
```

---

## SalaryDeduction

Responsibilities:

- Compute government deductions
- Calculate total deductions

Possible Methods:

```java
calculateSSS()
calculatePhilHealth()
calculatePagibig()
calculateTax()
```

---

# System Flow

## 1. User Login

Handled by:

```text
UserLogin
```

Flow:

1. User enters username and password
2. System validates inputs
3. System authenticates credentials
4. If valid:
   - User enters Employee Dashboard
5. If invalid:
   - Error message is displayed

---

## 2. Employee Dashboard

After successful login:

- Employee Dashboard is displayed
- User can view portal options
- User may logout from the system

---

# Validation Features

The system currently validates:

- Empty username field
- Empty password field
- Invalid login credentials

Validation messages are displayed using:

```java
JOptionPane.showMessageDialog()
```

---

# GUI and UI/UX Design

The application follows GUI and UI/UX principles by ensuring:

- Clear labels and buttons
- Organized layout and spacing
- Consistent interface structure
- User-friendly messages
- Immediate button response
- Input validation and feedback

---

# Features Implemented

## Authentication System

- Login validation
- Success and error messages
- Dashboard access control

---

## Employee Dashboard

- Employee Portal interface
- Navigation placeholders
- Logout button

---

## GUI Components

Implemented using Java Swing:

- JFrame
- JPanel
- JButton
- JLabel
- JTextField
- JPasswordField
- JCheckBox

---

# Repository Structure

```text
MotorPHEmployeeApp
│
├── src
│   └── motorphemployeeapp
│       ├── MotorPHEmployeeApp.java
│       ├── UserLogin.java
│       ├── LoginForm2.java
│       └── EmployeeDashboard.java
│
├── images
│   └── motorcycle.png.jpg
│
├── manifest.mf
└── README.md
```

---

# Tools Used

- Java
- Java Swing
- Apache NetBeans IDE
- GitHub

---

# Future Improvements

Planned future improvements include:

- Attendance management module
- Payroll computation module
- Employee information management
- CSV file handling
- Database integration
- Role-based access improvements
- Payroll reporting

---

# Author

Abigail Lausing

MO-IT103 Computer Programming 2
