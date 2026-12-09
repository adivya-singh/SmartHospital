package com.smarthospital;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DataStore {

    // List.of and Map.of create concise, unmodifiable predefined data collections.
    public static final List<Doctor> DOCTORS = List.of(
            new Doctor(101, "Dr. Amit", "Cardiologist", 800),
            new Doctor(102, "Dr. Priya", "Dermatologist", 600),
            new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
            new Doctor(104, "Dr. Neha", "Dentist", 500),
            new Doctor(105, "Dr. Karan", "Orthopedic", 700)
    );

    public static final Map<Integer, Patient> PATIENTS = Map.of(
            201, new Patient(201, "Rahul"),
            202, new Patient(202, "Anita"),
            203, new Patient(203, "Vikram"),
            204, new Patient(204, "Meera"),
            205, new Patient(205, "Arjun")
    );

    // Appointments will be used by the later booking and reporting modules.
    public static final List<Appointment> APPOINTMENTS = new ArrayList<>();
    private static int nextAppointmentId = 5001;

    public static int generateAppointmentId() {
        return nextAppointmentId++;
    }

    private DataStore() {
        // This class only holds shared data; no DataStore object is needed.
    }
}
