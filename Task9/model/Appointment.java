package model;

import java.time.LocalDateTime;

public class Appointment {
    private final int tokenNumber;
    private final Patient patient;
    private final Doctor doctor;
    private final LocalDateTime dateTime;
    private String status;

    public Appointment(int tokenNumber, Patient patient, Doctor doctor, LocalDateTime dateTime) {
        if (tokenNumber <= 0) throw new IllegalArgumentException("Token must be positive.");
        if (patient == null || doctor == null || dateTime == null) throw new IllegalArgumentException("Appointment details cannot be null.");
        this.tokenNumber = tokenNumber;
        this.patient = patient;
        this.doctor = doctor;
        this.dateTime = dateTime;
        this.status = "BOOKED";
    }

    public int getTokenNumber() { return tokenNumber; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public LocalDateTime getDateTime() { return dateTime; }
    public String getStatus() { return status; }

    public void cancel() {
        if (!"BOOKED".equals(status)) throw new IllegalStateException("Only booked appointments can be cancelled.");
        status = "CANCELLED";
    }
}
