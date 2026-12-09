package com.smarthospital;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        HospitalService hospitalService = new HospitalService();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                showMenu();
                System.out.print("Enter your choice: ");
                String choice = scanner.nextLine().strip();

                switch (choice) {
                    case "1" -> hospitalService.displayDoctors();
                    case "2" -> searchDoctors(scanner, hospitalService);
                    case "3" -> searchPatient(scanner, hospitalService);
                    case "4" -> displayDoctorsAboveFee(hospitalService);
                    case "5" -> displayDoctorsSortedByFee(hospitalService);
                    case "0" -> running = false;
                    default -> System.out.println("Please enter a valid menu choice.");
                }
                System.out.println();
            }
        }
        System.out.println("Application closed.");
    }

    private static void showMenu() {
        System.out.println("=== SMART HOSPITAL: MODULE 1 ===");
        System.out.println("1. Display all doctors");
        System.out.println("2. Search doctors by specialization");
        System.out.println("3. Search patient by ID");
        System.out.println("4. Show doctors with fees above Rs. 600");
        System.out.println("5. Sort doctors by consultation fee");
        System.out.println("0. Exit");
    }

    private static void searchDoctors(Scanner scanner, HospitalService service) {
        System.out.print("Enter specialization: ");
        String specialization = scanner.nextLine().strip();
        if (specialization.isBlank()) {
            System.out.println("Specialization cannot be blank.");
            return;
        }
        var doctors = service.searchDoctorsBySpecialization(specialization);
        if (doctors.isEmpty()) {
            System.out.println("No doctors found for that specialization.");
        } else {
            doctors.forEach(doctor -> System.out.printf(
                    "ID: %d | Name: %s | Specialization: %s | Fee: Rs. %.0f%n",
                    doctor.id(), doctor.name(), doctor.specialization(), doctor.consultationFee()));
        }
    }

    private static void searchPatient(Scanner scanner, HospitalService service) {
        System.out.print("Enter patient ID: ");
        try {
            int patientId = Integer.parseInt(scanner.nextLine().strip());
            service.searchPatientById(patientId).ifPresentOrElse(
                    System.out::println, // Method reference: print the found Patient record.
                    () -> System.out.println("No patient found with ID " + patientId + "."));
        } catch (NumberFormatException exception) {
            System.out.println("Patient ID must be a whole number.");
        }
    }

    private static void displayDoctorsAboveFee(HospitalService service) {
        System.out.println("Doctors with consultation fees above Rs. 600:");
        service.getDoctorsWithFeesAbove600().forEach(doctor -> System.out.printf(
                "ID: %d | Name: %s | Specialization: %s | Fee: Rs. %.0f%n",
                doctor.id(), doctor.name(), doctor.specialization(), doctor.consultationFee()));
    }

    private static void displayDoctorsSortedByFee(HospitalService service) {
        System.out.println("Doctors sorted by consultation fee (lowest first):");
        service.getDoctorsSortedByFee().forEach(doctor -> System.out.printf(
                "ID: %d | Name: %s | Specialization: %s | Fee: Rs. %.0f%n",
                doctor.id(), doctor.name(), doctor.specialization(), doctor.consultationFee()));
    }
}
