# Bayt Al Hekma Library Management System

A Java console application for managing a library's items and members, with support for borrowing, returning, and calculating late fees.

## Features

- Add and manage Books, Magazines, and DVDs.
- Register Students and Teachers.
- Display all library items and registered members.
- Borrow and return items.
- Enforce borrowing limits for different member types.
- Track item availability and current borrowers.
- Calculate late return fees based on item type.
- Prevent duplicate IDs and invalid operations.

## Technologies

- Java 17+
- Object-Oriented Programming (OOP)
- Arrays for data storage

## Project Structure

The project uses separate classes to represent library items, members, and library operations.

- `LibraryItem`: Abstract parent class for all library items.
- `Book`, `Magazine`, `Dvd`: Specific library item types.
- `Member`: Abstract parent class for library members.
- `Student`, `Teacher`: Specific member types.
- `Library`: Manages items, members, borrowing, and returning.
- `Main`: Application entry point and console menu.
- `HelperMethods`: Handles user input and menu operations.

## How to Run

1. Clone or download the repository.
2. Open the project in a Java IDE.
3. Make sure Java 17 or later is installed.
4. Run `Main.java`.

## Data Storage

The application stores data in memory using fixed-size arrays. Data is not saved after the program terminates.

## Assignment

Developed as an Object-Oriented Programming assignment to practice inheritance, abstraction, encapsulation, polymorphism, and array-based data management.
