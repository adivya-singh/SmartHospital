package com.smarthospital;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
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
                    case "4" -> bookAppointment(scanner, hospitalService);
                    case "5" -> displayAppointments(hospitalService.getAllAppointments());
                    case "6" -> searchAppointment(scanner, hospitalService);
                    case "7" -> cancelAppointment(scanner, hospitalService);
                    case "8" -> displayAppointments(hospitalService.getAppointmentsForToday());
                    case "9", "10" -> System.out.println("Report generation will be added in Module 3.");
                    case "11" -> running = false;
                    case "12" -> displayDoctorsAboveFee(hospitalService);
                    case "13" -> displayDoctorsSortedByFee(hospitalService);
                    default -> System.out.println("Please enter a valid menu choice.");
                }
                System.out.println();
            }
        }
        System.out.println("Application closed.");
    }

    private static void showMenu() {
        System.out.println("=== SMART HOSPITAL: MODULES 1 AND 2 ===");
        System.out.println("1. Display all doctors");
        System.out.println("2. Search doctors by specialization");
        System.out.println("3. Search patient by ID");
        System.out.println("4. Book appointment");
        System.out.println("5. Display all appointments");
        System.out.println("6. Search appointment by ID");
        System.out.println("7. Cancel appointment");
        System.out.println("8. Display today's appointments");
        System.out.println("9. Generate hospital report (Module 3)");
        System.out.println("10. Generate async report (Module 3)");
        System.out.println("11. Exit");
        System.out.println("12. Show doctors with fees above Rs. 600");
        System.out.println("13. Sort doctors by consultation fee");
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

    private static void bookAppointment(Scanner scanner, HospitalService service) {
        try {
            System.out.print("Enter patient ID: ");
            String patientInput = scanner.nextLine().strip();
            if (patientInput.isBlank()) {
                System.out.println("Patient ID cannot be blank.");
                return;
            }
            int patientId = Integer.parseInt(patientInput);
            if (service.searchPatientById(patientId).isEmpty()) {
                System.out.println("Invalid patient ID.");
                return;
            }

            System.out.print("Enter doctor ID: ");
            String doctorInput = scanner.nextLine().strip();
            if (doctorInput.isBlank()) {
                System.out.println("Doctor ID cannot be blank.");
                return;
            }
            int doctorId = Integer.parseInt(doctorInput);
            if (service.findDoctorById(doctorId).isEmpty()) {
                System.out.println("Invalid doctor ID.");
                return;
            }

            System.out.print("Enter appointment date (yyyy-MM-dd): ");
            String dateInput = scanner.nextLine().strip();
            if (dateInput.isBlank()) {
                System.out.println("Appointment date cannot be blank.");
                return;
            }
            LocalDate date = LocalDate.parse(dateInput);

            System.out.print("Enter appointment time (HH:mm): ");
            String timeInput = scanner.nextLine().strip();
            if (timeInput.isBlank()) {
                System.out.println("Appointment time cannot be blank.");
                return;
            }
            LocalTime time = LocalTime.parse(timeInput);

            service.bookAppointment(patientId, doctorId, date, time)
                    .ifPresentOrElse(
                            Main::printAppointment,
                            () -> System.out.println("That doctor already has a booked appointment at that date and time."));
        } catch (NumberFormatException exception) {
            System.out.println("Patient and doctor IDs must be whole numbers.");
        } catch (DateTimeParseException exception) {
            System.out.println("Invalid date or time. Use yyyy-MM-dd for date and HH:mm for time.");
        }
    }

    private static void searchAppointment(Scanner scanner, HospitalService service) {
        System.out.print("Enter appointment ID: ");
        try {
            String input = scanner.nextLine().strip();
            if (input.isBlank()) {
                System.out.println("Appointment ID cannot be blank.");
                return;
            }
            int appointmentId = Integer.parseInt(input);
            service.findAppointmentById(appointmentId).ifPresentOrElse(
                    Main::printAppointment,
                    () -> System.out.println("No appointment found with ID " + appointmentId + "."));
        } catch (NumberFormatException exception) {
            System.out.println("Appointment ID must be a whole number.");
        }
    }

    private static void cancelAppointment(Scanner scanner, HospitalService service) {
        System.out.print("Enter appointment ID to cancel: ");
        try {
            String input = scanner.nextLine().strip();
            if (input.isBlank()) {
                System.out.println("Appointment ID cannot be blank.");
                return;
            }
            int appointmentId = Integer.parseInt(input);
            if (service.cancelAppointment(appointmentId)) {
                System.out.println("Appointment cancelled successfully.");
                service.findAppointmentById(appointmentId).ifPresent(Main::printAppointment);
            } else {
                System.out.println("Appointment was not found or is already cancelled.");
            }
        } catch (NumberFormatException exception) {
            System.out.println("Appointment ID must be a whole number.");
        }
    }

    private static void displayAppointments(java.util.List<Appointment> appointments) {
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }
        appointments.forEach(Main::printAppointment);
    }

    private static void printAppointment(Appointment appointment) {
        System.out.printf("Appointment ID: %d | Patient: %s | Doctor: %s | Date: %s | Time: %s | Fee: Rs. %.0f | Status: %s%n",
                appointment.id(), appointment.patientName(), appointment.doctorName(),
                appointment.date(), appointment.time(), appointment.fee(), appointment.statusLabel());
    }
}
