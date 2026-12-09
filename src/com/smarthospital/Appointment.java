package com.smarthospital;

import java.time.LocalDate;
import java.time.LocalTime;

/** An immutable appointment record with its related patient and doctor IDs. */
public record Appointment(
        int id,
        int patientId,
        String patientName,
        int doctorId,
        String doctorName,
        LocalDate date,
        LocalTime time,
        double fee,
        AppointmentStatus status) {

    /** Return a copy so appointment records can be updated without mutation. */
    public Appointment withStatus(AppointmentStatus newStatus) {
        return new Appointment(id, patientId, patientName, doctorId, doctorName,
                date, time, fee, newStatus);
    }

    /** Pattern matching identifies the permitted status type; switch returns its label. */
    public String statusLabel() {
        if (status instanceof BookingStatus bookingStatus) {
            return switch (bookingStatus) {
                case BOOKED -> "BOOKED";
                case CANCELLED -> "CANCELLED";
            };
        }
        throw new IllegalStateException("Unknown appointment status.");
    }
}

/** Only these status values can be used by an appointment. */
sealed interface AppointmentStatus permits BookingStatus {
}

enum BookingStatus implements AppointmentStatus {
    BOOKED,
    CANCELLED
}
