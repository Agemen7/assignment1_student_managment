
# Student Management System

## 1. Project Overview

This project is a Student Management System developed using Java.

The main goal is to manage student information and course data.

The project uses Object-Oriented Programming (OOP) concepts such as classes, objects, constructors, encapsulation, arrays and methods.

## 2. Class Descriptions

### Student Class

The Student class stores student information:
- Name
- ID
- Major
- GPA
- Credits

It includes a constructor, getters, setters and methods to update GPA, add credits and check honors status.

A student is an honors student if their GPA is 3.5 or higher.

### Course Class

The Course class stores course information:
- Course name
- Instructor
- Array of students

It can add students, calculate average GPA and find the student with the highest credits.

The Course class uses an array of Student objects.

### Main Class

The Main class runs the program.

It creates five students, updates their GPA and credits, adds them to a course and processes student data.

It also finds the top student, counts honors students and calculates total credits.

## 3. How to Compile and Run

Open the terminal in the src folder and use:

```bash
javac *.java
java Main
```

## 4. Screenshots

Screenshots of the program output will be added here.

## 5. Reflection

During this assignment, I learned how to create classes and objects in Java.

I practiced encapsulation, constructors, getters, setters and arrays of objects.

One challenge was working with arrays and calculating student results.

This assignment helped me understand Object-Oriented Programming better.
