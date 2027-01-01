/*
 * TASK 8: Introduce Abstraction and Interfaces
 * Demonstrates an abstract class and multiple interfaces.
 */
public class Main {

    // Abstract class: common patient data and partially implemented behaviour.
    static abstract class Patient {
        protected int patientId;
        protected String name;

        Patient(int patientId, String name) {
            this.patientId = patientId;
            this.name = name;
        }

        abstract int calculatePriority();

        void displayDetails() {
            System.out.println("Patient ID: " + patientId);
            System.out.println("Patient Name: " + name);
        }
    }

    // Interface 1: defines notification behaviour.
    interface Notifiable {
        void sendNotification(String message);

        default void showNotificationChannel() {
            System.out.println("Notification channel: SMS");
        }

        static boolean isValidMessage(String message) {
            return message != null && !message.trim().isEmpty();
        }
    }

    // Interface 2: defines payment behaviour.
    interface Payable {
        void makePayment(double amount);
    }

    // One class extends Patient and implements two interfaces.
    static class AppointmentPatient extends Patient
            implements Notifiable, Payable {

        AppointmentPatient(int patientId, String name) {
            super(patientId, name);
        }

        @Override
        int calculatePriority() {
            return 2;
        }

        @Override
        public void sendNotification(String message) {
            if (Notifiable.isValidMessage(message)) {
                System.out.println("Notification sent to " + name + ": " + message);
            } else {
                System.out.println("Invalid notification message.");
            }
        }

        @Override
        public void makePayment(double amount) {
            if (amount >= 0) {
                System.out.println("Payment received: Rs." + amount);
            } else {
                System.out.println("Invalid payment amount.");
            }
        }
    }

    public static void main(String[] args) {
        AppointmentPatient patient =
                new AppointmentPatient(101, "Arun");

        System.out.println("COMMUNITY HEALTH CENTRE");
        System.out.println("-----------------------");

        System.out.println("\\nPATIENT DETAILS");
        patient.displayDetails();
        System.out.println("Priority: " + patient.calculatePriority());

        System.out.println("\\nINTERFACE IMPLEMENTATION");
        patient.showNotificationChannel();
        patient.sendNotification("Your appointment is confirmed.");
        patient.makePayment(250.0);

        System.out.println("\\nSTATIC INTERFACE METHOD");
        System.out.println("Valid message: "
                + Notifiable.isValidMessage("Appointment confirmed"));
    }
}

/*
 * Justification:
 * Patient is abstract because it contains common patient information, while
 * each patient category provides its own calculatePriority() implementation.
 * Notifiable represents the ability to send notifications.
 * Payable represents the ability to make payments.
 * AppointmentPatient implements both interfaces, showing multiple-interface
 * implementation in Java.
 * The default method provides reusable notification-channel behaviour.
 * The static method validates a message and is called using the interface name.
 */
