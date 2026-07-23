# Quantum Radar System

A simple Java OOP implementation of a Quantum Radar System that detects traffic violations based on configurable rules.

## Features

- Receive vehicle observations.
- Detect traffic violations.
- Generate fines.
- Get all possible fines.
- Get all violated rules with their counts.
- Extensible design using the Open/Closed Principle.

---

## Requirements

- Java JDK 17 or later (JDK 11+ should also work if compatible with your project).
- IntelliJ IDEA (recommended) or any Java IDE.

---

## Clone the Repository

```bash
git clone https://github.com/YoussefAbdeen4/Fawry-Quantum-Internship-Challenge-.git
```

---

## Open the Project

1. Open **IntelliJ IDEA**.
2. Click **Open**.
3. Select the project folder.
4. Wait until the project is indexed.

---

## Compile and Run

Navigate to the `Main` class located inside the `src` folder and run it.

Or compile manually:

```bash
javac -d out src/**/*.java
```

Run the application:

```bash
java -cp out Main
```

> If you're using IntelliJ IDEA, simply right-click `Main.java` and choose **Run 'Main.main()'**.

---

## Project Structure

```
src
│
├── Controllers
├── Enums
├── Models
├── Rules
└── Main.java
```

---

## Design Principles

This Task follows the **Open/Closed Principle (OCP)** by implementing each traffic rule as a separate class through the `IRadarRules` interface, allowing new rules to be added without modifying the radar logic.

---

## Author

Youssef Abdeen
