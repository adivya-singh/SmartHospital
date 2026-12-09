package com.smarthospital;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class HospitalService {

    // Supplier demonstrates providing the shared doctor list on request.
    private final Supplier<List<Doctor>> doctorSupplier = () -> DataStore.DOCTORS;

    public List<Doctor> getAllDoctors() {
        return doctorSupplier.get();
    }

    public void displayDoctors() {
        // Function maps each Doctor record to readable text; Consumer prints it.
        Function<Doctor, String> formatDoctor = doctor -> String.format(
                "ID: %d | Name: %s | Specialization: %s | Fee: Rs. %.0f",
                doctor.id(), doctor.name(), doctor.specialization(), doctor.consultationFee());
        Consumer<Doctor> printDoctor = doctor -> System.out.println(formatDoctor.apply(doctor));

        getAllDoctors().stream().forEach(printDoctor);
    }

    public List<Doctor> searchDoctorsBySpecialization(String specialization) {
        String requestedSpecialization = specialization.strip();
        Predicate<Doctor> matchesSpecialization = doctor ->
                doctor.specialization().equalsIgnoreCase(requestedSpecialization);

        return getAllDoctors().stream()
                .filter(matchesSpecialization)
                .toList();
    }

    public Optional<Patient> searchPatientById(int patientId) {
        return Optional.ofNullable(DataStore.PATIENTS.get(patientId));
    }

    public List<Doctor> getDoctorsWithFeesAbove600() {
        Predicate<Doctor> feeAbove600 = doctor -> doctor.consultationFee() > 600;
        return getAllDoctors().stream()
                .filter(feeAbove600)
                .toList();
    }

    public List<Doctor> getDoctorsSortedByFee() {
        return getAllDoctors().stream()
                .sorted(Comparator.comparingDouble(Doctor::consultationFee))
                .toList();
    }

    public Optional<Doctor> findDoctorById(int doctorId) {
        return getAllDoctors().stream()
                .filter(doctor -> doctor.id() == doctorId)
                .findFirst();
    }

    /** Empty means either ID is unknown or the requested doctor slot is already booked. */
    public Optional<Appointment> bookAppointment(
            int patientId, int doctorId, LocalDate date, LocalTime time) {
        Optional<Patient> patient = searchPatientById(patientId);
        Optional<Doctor> doctor = findDoctorById(doctorId);

        if (patient.isEmpty() || doctor.isEmpty()) {
            return Optional.empty();
        }

        boolean slotAlreadyBooked = DataStore.APPOINTMENTS.stream().anyMatch(appointment ->
                appointment.doctorId() == doctorId
                        && appointment.date().equals(date)
                        && appointment.time().equals(time)
                        && appointment.status() instanceof BookingStatus status
                        && status == BookingStatus.BOOKED);
        if (slotAlreadyBooked) {
            return Optional.empty();
        }

        Patient selectedPatient = patient.orElseThrow();
        Doctor selectedDoctor = doctor.orElseThrow();
        Appointment appointment = new Appointment(
                DataStore.generateAppointmentId(),
                selectedPatient.id(), selectedPatient.name(),
                selectedDoctor.id(), selectedDoctor.name(),
                date, time, selectedDoctor.consultationFee(), BookingStatus.BOOKED);
        DataStore.APPOINTMENTS.add(appointment);
        return Optional.of(appointment);
    }

    public Optional<Appointment> findAppointmentById(int appointmentId) {
        return DataStore.APPOINTMENTS.stream()
                .filter(appointment -> appointment.id() == appointmentId)
                .findFirst();
    }

    public List<Appointment> getAllAppointments() {
        return List.copyOf(DataStore.APPOINTMENTS);
    }

    public List<Appointment> getAppointmentsForToday() {
        LocalDate today = LocalDate.now();
        return DataStore.APPOINTMENTS.stream()
                .filter(appointment -> appointment.date().equals(today))
                .toList();
    }

    /** @return true only when a booked appointment was changed to cancelled. */
    public boolean cancelAppointment(int appointmentId) {
        for (int index = 0; index < DataStore.APPOINTMENTS.size(); index++) {
            Appointment appointment = DataStore.APPOINTMENTS.get(index);
            if (appointment.id() == appointmentId
                    && appointment.status() instanceof BookingStatus status
                    && status == BookingStatus.BOOKED) {
                DataStore.APPOINTMENTS.set(index, appointment.withStatus(BookingStatus.CANCELLED));
                return true;
            }
        }
        return false;
    }
}
