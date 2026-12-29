/*
 * TASK 6: Build an Inheritance Hierarchy
 */
public class Main {
    static class Patient {
        protected int patientId;
        protected String name;

        Patient(int patientId, String name) {
            this.patientId = patientId;
            this.name = name;
            System.out.println("Patient constructor executed.");
        }

        void displayDetails() {
            System.out.println("ID: " + patientId + ", Name: " + name);
        }

        int getPriority() {
            return 3; // default walk-in priority
        }
    }

    static class WalkInPatient extends Patient {
        private int arrivalToken;

        WalkInPatient(int patientId, String name, int arrivalToken) {
            super(patientId, name);
            this.arrivalToken = arrivalToken;
            System.out.println("WalkInPatient constructor executed.");
        }

        @Override
        int getPriority() { return 3; }
    }

    static class AppointmentPatient extends Patient {
        private String appointmentTime;

        AppointmentPatient(int patientId, String name, String appointmentTime) {
            super(patientId, name);
            this.appointmentTime = appointmentTime;
            System.out.println("AppointmentPatient constructor executed.");
        }

        @Override
        int getPriority() { return 2; }
    }

    static class EmergencyPatient extends Patient {
        private String emergencyDescription;

        EmergencyPatient(int patientId, String name, String emergencyDescription) {
            super(patientId, name);
            this.emergencyDescription = emergencyDescription;
            System.out.println("EmergencyPatient constructor executed.");
        }

        @Override
        int getPriority() { return 1; }
    }

    public static void main(String[] args) {
        Patient p1 = new WalkInPatient(101, "Arun", 15);
        Patient p2 = new AppointmentPatient(102, "Meena", "11:00");
        Patient p3 = new EmergencyPatient(103, "Ravi", "Urgent assessment");

        Patient[] patients = {p1, p2, p3};
        System.out.println("\\nPatients in priority order (lower number = higher priority):");
        for (Patient patient : patients) {
            patient.displayDetails();
            System.out.println("Priority: " + patient.getPriority());
        }
    }
}

/*
 * UML (text form)
 *
 *                    Patient
 *                 /     |      \\
 *                /      |       \\
 *       WalkInPatient AppointmentPatient EmergencyPatient
 *
 * Patient contains shared patientId, name and displayDetails().
 * Each subclass adds category-specific information and overrides getPriority().
 * Constructor order: Patient constructor runs first through super(), then subclass.
 *
 * Inheritance is suitable if categories have genuinely different behaviour.
 * If a patient's category can change frequently, composition (a Patient having a
 * PatientCategory/Priority object) is more flexible and avoids rigid class types.
 */
