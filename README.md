# Parking Lot Management System (Core Java)

## Overview
The **Parking Lot Management System** is a console-based application built using **Core Java and Object-Oriented Programming (OOP)** concepts. It simulates a real-world parking lot where vehicles can park, receive a ticket, and leave using the ticket ID.

This project demonstrates how OOP principles can be used to design a simple real-world system.

---

## Features
- Park vehicles (Car, Bike, Truck)
- Automatic slot allocation
- Parking ticket generation
- Remove vehicle using ticket ID
- Display available parking slots
- Console-based menu interface

---

## OOP Concepts Used
- **Abstraction** – `Vehicle` abstract class
- **Inheritance** – `Car`, `Bike`, `Truck` extend `Vehicle`
- **Encapsulation** – Private variables with getters
- **Polymorphism** – Vehicle objects handled via parent class
- **Collections** – `ArrayList` and `HashMap` for slot and ticket management

---

## Project Structure
parking-lot-system
│
├── Main.java
├── ParkingLot.java
├── ParkingSlot.java
├── Ticket.java│
└── vehicle
  ├── Vehicle.java
  ├── Car.java
  ├── Bike.java
  └── Truck.java


---

## How It Works
1. A vehicle enters the parking lot.
2. The system assigns the **first available parking slot**.
3. A **ticket is generated** for the vehicle.
4. When leaving, the user enters the **ticket ID** to remove the vehicle.
5. The slot becomes available again.

---


---

## Technologies Used
- Java (Core Java)
- Object-Oriented Programming
- Java Collections Framework

