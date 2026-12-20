README.md
# Car Rental Management System

A Java Swing desktop application built using Object-Oriented Programming (OOP) principles to manage rental vehicles, availability status, and daily rates.

## OOP Concepts Used
- **Abstraction:** `Vehicle` abstract base class
- **Inheritance & Polymorphism:** `RentalCar` extends `Vehicle` and overrides `displayInfo()`
- **Encapsulation:** Private fields with getters, setters, and form validation
- **Layered Architecture:** Organized into `main`, `model`, `service`, and `ui` packages

## Features
- Add, update, delete, and search rental cars by Vehicle ID
- Live fleet summary badges (Total, Available, Rented)
- Color-coded availability status inside a clean Swing `JTable`
- Input validation and confirmation dialogs

## How to Run
1. Import the project into Eclipse (or any Java IDE).
2. Run `src/main/Main.java` as a Java Application.
