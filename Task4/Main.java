/*
 * TASK 4: Design Classes, Objects and Constructors
 */
public class Main {
    static class Patient {
        private final int patientId;
        private final String name;
        private final int age;

        Patient(int patientId, String name) {
            this(patientId, name, 0); // constructor overloading
        }

        Patient(int patientId, String name, int age) {
            if (patientId <= 0 || name == null || name.isBlank()
                    || age < 0 || age > 120) {
                throw new IllegalArgumentException("Invalid patient details");
            }
            this.patientId = patientId;
            this.name = name;
            this.age = age;
        }

        String getName() { return name; }
        int getPatientId() { return patientId; }
    }

    static class Doctor {
        private final int doctorId;
        private final String name;
        private final String specialization;

        Doctor(int doctorId, String name, String specialization) {
            if (doctorId <= 0 || name == null || name.isBlank()
                    || specialization == null || specialization.isBlank()) {
                throw new IllegalArgumentException("Invalid doctor details");
            }
            this.doctorId = doctorId;
            this.name = name;
            this.specialization = specialization;
        }

        String getName() { return name; }
    }

    static class Appointment {
        private final int tokenNumber;
        private final Patient patient;
        private final Doctor doctor;
        private final String dateTime;
        private String status;

        Appointment(int tokenNumber, Patient patient, Doctor doctor, String dateTime) {
            if (tokenNumber <= 0 || patient == null || doctor == null
                    || dateTime == null || dateTime.isBlank()) {
                throw new IllegalArgumentException("Invalid appointment");
            }
            this.tokenNumber = tokenNumber;
            this.patient = patient;
            this.doctor = doctor;
            this.dateTime = dateTime;
            this.status = "BOOKED";
        }

        void cancel() { status = "CANCELLED"; }
        void display() {
            System.out.println("Token " + tokenNumber + ": " + patient.getName()
                    + " with " + doctor.getName() + " at " + dateTime + " [" + status + "]");
        }
    }

    static class Bill {
        private final int billId;
        private final Appointment appointment;
        private final long feePaise;
        private boolean paid;

        Bill(int billId, Appointment appointment, long feePaise) {
            if (billId <= 0 || appointment == null || feePaise < 0) {
                throw new IllegalArgumentException("Invalid bill");
            }
            this.billId = billId;
            this.appointment = appointment;
            this.feePaise = feePaise;
            this.paid = false;
        }

        void markPaid() { paid = true; }
        void display() {
            System.out.println("Bill " + billId + " | Rs." + feePaise / 100.0
                    + " | Paid: " + paid);
        }
    }

    public static void main(String[] args) {
        Patient patient = new Patient(101, "Arun", 21);
        Doctor doctor = new Doctor(201, "Dr. Kumar", "General Medicine");
        Appointment appointment =
                new Appointment(1, patient, doctor, "2026-12-29 10:00");
        Bill bill = new Bill(301, appointment, 30000L);

        appointment.display();
        bill.display();
        bill.markPaid();
        bill.display();
    }
}

/*
 * Relationship:
 * Patient 1 ---- many Appointment
 * Doctor  1 ---- many Appointment
 * Appointment 1 ---- 1 Bill
 *
 * super is used when a subclass calls a parent constructor (demonstrated in Task 6).
 * private fields, validation and final identifiers prevent invalid object states.
 */
