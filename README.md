# Smart Hospital Appointment Management System

A console-based Hospital Appointment Management System developed using Core Java 21.

The application helps hospital staff manage doctors, patients, appointments, and hospital reports through a simple menu-driven interface.

## Technologies Used

- Java 21
- IntelliJ IDEA
- Git
- GitHub

## Project Features

### Module 1: Doctor & Patient Management

- Display all doctors.
- Search doctors by specialization.
- Search patients using Patient ID.
- Filter doctors based on consultation fees.
- Sort doctors by consultation fees.
- Use Java Stream API and Functional Interfaces.

### Module 2: Appointment Booking & Management

- Book appointments using Patient ID and Doctor ID.
- Automatically calculate consultation fees.
- Generate unique appointment IDs.
- Search appointments by ID.
- Display all appointments.
- Cancel appointments.
- Display today's appointments.
- Prevent duplicate doctor bookings for the same date and time.
- Validate patient and doctor IDs.

### Module 3: Hospital Analytics & Asynchronous Reports

- Calculate total appointments.
- Count booked and cancelled appointments.
- Calculate total revenue.
- Identify the doctor with the highest number of appointments.
- Group appointments by doctor.
- Generate asynchronous hospital reports.

**Status:** Under development.

## Java Concepts Demonstrated

- Records
- Lambda Expressions
- Predicate, Function, Consumer and Supplier
- Method References
- Stream API
- Optional
- LocalDate and LocalTime
- Switch Expressions
- Sealed Interfaces and Pattern Matching
- Collectors API
- Callable and Future
- ExecutorService
- CompletableFuture
- thenApply() and thenAccept()
- Text Blocks and var

## Project Structure

```text
SmartHospital/
│
├── src/
│   └── com/
│       └── smarthospital/
│           ├── Main.java
│           ├── Doctor.java
│           ├── Patient.java
│           ├── Appointment.java
│           ├── DataStore.java
│           ├── HospitalService.java
│           └── ReportService.java
│
├── README.md
└── .gitignore
```

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/adivya-singh/SmartHospital.git

