package com.smarthospital;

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
}
