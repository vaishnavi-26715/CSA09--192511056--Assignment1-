/*
 * TASK 7: Override Behaviour and Use Polymorphism
 * Demonstrates overloading, overriding and runtime polymorphism.
 */
public class Main {

    static class Patient {
        protected int patientId;
        protected String name;

        Patient(int patientId, String name) {
            this.patientId = patientId;
            this.name = name;
        }

        // Method overloading: same method name, different parameters.
        double calculateFee() {
            return 250.0;
        }

        double calculateFee(boolean seniorCitizen) {
            return seniorCitizen ? 200.0 : 250.0;
        }

        // Method overridden by child classes.
        int calculatePriority() {
            return 3;
        }

        // final method cannot be overridden.
        final void displayPatientId() {
            System.out.println("Patient ID: " + patientId);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Patient)) return false;
            Patient other = (Patient) obj;
            return patientId == other.patientId;
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(patientId);
        }

        void display() {
            System.out.println(name + " | Priority: " + calculatePriority()
                    + " | Fee: Rs." + calculateFee());
        }
    }

    static class WalkInPatient extends Patient {
        WalkInPatient(int patientId, String name) {
            super(patientId, name);
        }

        @Override
        int calculatePriority() {
            return 3;
        }
    }

    static class AppointmentPatient extends Patient {
        AppointmentPatient(int patientId, String name) {
            super(patientId, name);
        }

        @Override
        int calculatePriority() {
            return 2;
        }
    }

    static class EmergencyPatient extends Patient {
        EmergencyPatient(int patientId, String name) {
            super(patientId, name);
        }

        @Override
        int calculatePriority() {
            return 1;
        }

        @Override
        double calculateFee() {
            return 0.0; // Example: emergency assessment fee waived.
        }
    }

    public static void main(String[] args) {
        Patient[] patients = {
            new WalkInPatient(101, "Arun"),
            new AppointmentPatient(102, "Meena"),
            new EmergencyPatient(103, "Ravi")
        };

        System.out.println("COMMUNITY HEALTH CENTRE");
        System.out.println("-----------------------");
        System.out.println("\\nPATIENT PRIORITY AND FEE DETAILS");

        // Runtime polymorphism: method call is selected by actual object type.
        for (Patient patient : patients) {
            patient.display();
        }

        System.out.println("\\nCOMPILE-TIME OVERLOADING");
        Patient sample = new Patient(104, "Kavya");
        System.out.println("Normal fee: Rs." + sample.calculateFee());
        System.out.println("Senior citizen fee: Rs."
                + sample.calculateFee(true));

        System.out.println("\\nOBJECT METHODS");
        Patient another = new Patient(104, "Kavya");
        System.out.println("sample.equals(another): " + sample.equals(another));
        System.out.println("sample.hashCode(): " + sample.hashCode());

        System.out.println("\\nFINAL METHOD");
        sample.displayPatientId();
    }
}

/*
 * Trace of dynamic dispatch:
 * patients[2] refers to an EmergencyPatient object.
 * Calling calculatePriority() executes EmergencyPatient.calculatePriority()
 * and returns 1, although the reference type is Patient.
 *
 * @Override makes the compiler verify that a method really overrides a parent method.
 * final prevents displayPatientId() from being overridden.
 * equals() compares patient IDs; hashCode() uses the same ID so equal objects
 * produce equal hash codes.
 */
