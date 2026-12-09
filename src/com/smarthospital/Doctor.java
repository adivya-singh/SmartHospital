package com.smarthospital;

/** Basic information about a hospital doctor. */
public record Doctor(int id, String name, String specialization, double consultationFee) {
}
