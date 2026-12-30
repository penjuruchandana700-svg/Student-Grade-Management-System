Student Grade Management System
Description

This is a Java-based Student Grade Management System that uses predefined student details to calculate total marks, percentage, and grades.

Features
Stores predefined student details.
Calculates total marks.
Calculates student percentage.
Assigns grades based on percentage.
Rejects duplicate roll numbers.
Displays student reports.
Identifies the class topper.
Searches students using roll numbers.
Technologies Used
Java
Object-Oriented Programming
Arrays
Loops
Conditional Statements
Grade Criteria
Percentage	Grade
90–100	A
75–89	B
60–74	C
40–59	D
Below 40	F
How to Compile

Install JDK and open the terminal in the project folder.

bash
javac Main.java

How to Run
bash
java Main

Sample Output
text
========== STUDENT REPORT ==========

Name            Roll Number  Total      Percentage  Grade
------------------------------------------------------------
Rahul           101          440        88.00       B
Priya           102          410        82.00       B
Arjun           103          350        70.00       C

========== CLASS TOPPER ==========
Name        : Rahul
Roll Number : 101
Total Marks : 440
Percentage  : 88.0
Grade       : B

Searching for Roll Number: 102

Student Found!

Testing
Student details are predefined, so interactive text input validation is not applicable.
Duplicate roll numbers are checked before displaying the report.
Grade boundaries are handled using greater-than-or-equal-to conditions.
Author

Student Project
