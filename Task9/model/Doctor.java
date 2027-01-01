package model;

public class Doctor {
    private final int doctorId;
    private final String name;
    private final String specialization;

    public Doctor(int doctorId, String name, String specialization) {
        if (doctorId <= 0) throw new IllegalArgumentException("Doctor ID must be positive.");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Doctor name cannot be blank.");
        if (specialization == null || specialization.trim().isEmpty()) throw new IllegalArgumentException("Specialization cannot be blank.");
        this.doctorId = doctorId;
        this.name = name.trim();
        this.specialization = specialization.trim();
    }

    public int getDoctorId() { return doctorId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
}
