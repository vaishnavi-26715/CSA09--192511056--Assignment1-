import java.util.*;

/*
 * TASK 1: Analyse the Problem and Identify Objects
 * Health-centre system: inputs, outputs, candidate classes and business rules.
 */
public class Main {
    static class Patient {
        int patientId;
        String name;
        int age;
        String phone;

        Patient(int patientId, String name, int age, String phone) {
            this.patientId = patientId;
            this.name = name;
            this.age = age;
            this.phone = phone;
        }
    }

    static class Doctor {
        int doctorId;
        String name;
        String specialization;

        Doctor(int doctorId, String name, String specialization) {
            this.doctorId = doctorId;
            this.name = name;
            this.specialization = specialization;
        }
    }

    static class Appointment {
        int tokenNumber;
        Patient patient;
        Doctor doctor;
        String dateTime;
        String status;

        Appointment(int tokenNumber, Patient patient, Doctor doctor,
                    String dateTime, String status) {
            this.tokenNumber = tokenNumber;
            this.patient = patient;
            this.doctor = doctor;
            this.dateTime = dateTime;
            this.status = status;
        }
    }

    static class Bill {
        int billId;
        double consultationFee;
        boolean paid;

        Bill(int billId, double consultationFee, boolean paid) {
            this.billId = billId;
            this.consultationFee = consultationFee;
            this.paid = paid;
        }
    }

    public static void main(String[] args) {
        System.out.println("HEALTH-CENTRE SYSTEM ANALYSIS");

        System.out.println("\\nInputs: patient details, doctor choice, appointment date/time,");
        System.out.println("         emergency status and payment details.");
        System.out.println("Outputs: appointment confirmation, token, waiting list and bill.");

        System.out.println("\\nCandidate classes and responsibilities:");
        System.out.println("Patient      - stores patient identity and contact details.");
        System.out.println("Doctor       - stores doctor identity, speciality and availability.");
        System.out.println("Appointment  - links a patient to a doctor and time slot.");
        System.out.println("Bill         - calculates and records consultation payment.");
        System.out.println("HealthCentre - coordinates registration, booking and queues.");

        System.out.println("\\nEntities vs attributes vs operations:");
        System.out.println("Entities: Patient, Doctor, Appointment, Bill.");
        System.out.println("Attributes: patientId, age, doctorName, dateTime, fee, status.");
        System.out.println("Operations: registerPatient(), bookAppointment(), generateBill().");

        System.out.println("\\nBusiness rules and assumptions:");
        System.out.println("1. Patient ID is unique within a health-centre branch.");
        System.out.println("2. A doctor cannot have two active appointments in the same slot.");
        System.out.println("3. Token numbers are unique for a doctor and service date.");
        System.out.println("4. Emergency patients are handled before routine patients.");
        System.out.println("5. Cancelled appointments release their time slots.");

        Patient p = new Patient(101, "Arun", 22, "9876543210");
        Doctor d = new Doctor(201, "Dr. Kumar", "General Medicine");
        Appointment a = new Appointment(1, p, d, "2026-12-29 10:00", "BOOKED");
        Bill b = new Bill(301, 300.00, false);

        System.out.println("\\nSample object: " + p.name + " -> " + d.name
                + " | Token: " + a.tokenNumber + " | Fee: Rs." + b.consultationFee);
    }
}
