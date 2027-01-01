package service;

import java.time.LocalDateTime;
import java.util.*;
import model.*;

public class HealthCentreService {
    private final Map<String, Patient> patients = new LinkedHashMap<String, Patient>();
    private final List<Appointment> appointments = new ArrayList<Appointment>();
    private final Queue<Patient> waitingQueue = new ArrayDeque<Patient>();
    private int nextToken = 1;
    private int nextBillId = 1;

    public Patient registerPatient(String id, String name, int age) {
        Patient patient = new Patient(id, name, age);
        if (patients.containsKey(patient.getId())) {
            throw new IllegalArgumentException("Patient ID already registered.");
        }
        patients.put(patient.getId(), patient);
        return patient;
    }

    public Appointment bookAppointment(Patient patient, Doctor doctor,
                                       LocalDateTime time, String mode) {
        if (patient == null || doctor == null || time == null) {
            throw new IllegalArgumentException("Appointment fields are required.");
        }
        for (Appointment existing : appointments) {
            if (existing.getDoctor().getId() == doctor.getId()
                    && existing.getTime().equals(time)) {
                throw new IllegalStateException("Appointment conflict: doctor is already booked.");
            }
        }
        Appointment appointment = new Appointment(nextToken++, patient, doctor, time, mode);
        appointments.add(appointment);
        return appointment;
    }

    public void addToWaitingQueue(Patient patient) {
        if (patient == null) throw new IllegalArgumentException("Patient is required.");
        waitingQueue.offer(patient);
    }

    public Patient callNextPatient() {
        return waitingQueue.poll();
    }

    public Bill generateBill(Appointment appointment, boolean eligibleForSubsidy) {
        if (appointment == null) throw new IllegalArgumentException("Appointment is required.");
        long feePaise;
        boolean subsidised = false;

        if ("TELECONSULT".equals(appointment.getMode())) {
            feePaise = 15000L; // Rs.150 tele-consult base fee
        } else {
            feePaise = 25000L; // Rs.250 in-person base fee
        }

        if (eligibleForSubsidy) {
            feePaise = feePaise / 2; // 50% subsidy
            subsidised = true;
        }
        return new Bill(nextBillId++, appointment.getPatient(), feePaise,
                appointment.getMode(), subsidised);
    }

    public int getRegisteredPatientCount() {
        return patients.size();
    }
}
