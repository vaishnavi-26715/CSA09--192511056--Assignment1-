package service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.Appointment;
import model.Doctor;
import model.Patient;

public class AppointmentService {
    private final List<Appointment> appointments = new ArrayList<Appointment>();
    private int nextToken = 1;

    public Appointment book(Patient patient, Doctor doctor, LocalDateTime dateTime) {
        if (patient == null || doctor == null || dateTime == null) {
            throw new IllegalArgumentException("Patient, doctor and date/time are required.");
        }
        for (Appointment existing : appointments) {
            if ("BOOKED".equals(existing.getStatus())
                    && existing.getDoctor().getDoctorId() == doctor.getDoctorId()
                    && existing.getDateTime().equals(dateTime)) {
                throw new IllegalStateException("Doctor already has an appointment at this time.");
            }
        }
        Appointment appointment = new Appointment(nextToken++, patient, doctor, dateTime);
        appointments.add(appointment);
        return appointment;
    }

    public List<Appointment> getAppointments() {
        return Collections.unmodifiableList(appointments);
    }
}
