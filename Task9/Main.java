package application;

import java.time.LocalDateTime;
import model.*;
import service.*;

public class Main {
    public static void main(String[] args) {
        Patient patient = new Patient("P101", "Arun", 65);
        Doctor doctor = new Doctor(201, "Dr. Kumar", "General Medicine");
        AppointmentService appointmentService = new AppointmentService();
        BillingService billingService = new BillingService();

        Appointment appointment = appointmentService.book(
                patient, doctor, LocalDateTime.of(2027, 1, 5, 10, 30));
        Bill bill = billingService.generateBill(patient, 25000L);

        System.out.println("COMMUNITY HEALTH CENTRE - TASK 9");
        System.out.println("Patient: " + patient.getPatientId() + " | " + patient.getName());
        System.out.println("Doctor: " + doctor.getName());
        System.out.println("Token: " + appointment.getTokenNumber());
        System.out.println("Appointment: " + appointment.getDateTime());
        System.out.println("Bill: Rs." + bill.getAmountPaise() / 100.0);
        System.out.println("Validation and encapsulation: successful.");
    }
}
