package model;

import java.time.LocalDateTime;

public class Appointment {
    private final int token;
    private final Patient patient;
    private final Doctor doctor;
    private final LocalDateTime time;
    private final String mode;

    public Appointment(int token, Patient patient, Doctor doctor, LocalDateTime time, String mode) {
        if (token <= 0 || patient == null || doctor == null || time == null) {
            throw new IllegalArgumentException("Invalid appointment details.");
        }
        if (!"IN_PERSON".equals(mode) && !"TELECONSULT".equals(mode)) {
            throw new IllegalArgumentException("Mode must be IN_PERSON or TELECONSULT.");
        }
        this.token = token;
        this.patient = patient;
        this.doctor = doctor;
        this.time = time;
        this.mode = mode;
    }

    public int getToken() { return token; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public LocalDateTime getTime() { return time; }
    public String getMode() { return mode; }
}
