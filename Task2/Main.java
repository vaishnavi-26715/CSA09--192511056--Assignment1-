import java.time.LocalDateTime;
import java.util.Arrays;

/*
 * TASK 2: Select Data Types and Represent the Data
 */
public class Main {
    public static void main(String[] args) {
        // Suitable Java data types:
        int patientId = 1001;                    // integer identifier
        int age = 21;                            // whole years
        LocalDateTime appointmentDateTime =
                LocalDateTime.of(2026, 12, 29, 10, 30);
        int tokenNumber = 12;                    // sequential token
        long consultationFeePaise = 30000L;      // Rs.300.00 in paise
        boolean paymentStatus = false;           // false = unpaid

        // doctors[i] corresponds to timeSlots[i] and waitingLists[i].
        String[] doctors = {"Dr. Kumar", "Dr. Priya"};
        String[][] timeSlots = {
            {"09:00", "09:30", "10:00"},
            {"10:00", "10:30"}
        };
        String[][] waitingLists = {
            {"P1001", "P1002"},
            {"P1003"}
        };

        System.out.println("PATIENT / APPOINTMENT DATA");
        System.out.println("Patient ID: " + patientId);
        System.out.println("Age: " + age);
        System.out.println("Appointment: " + appointmentDateTime);
        System.out.println("Token: " + tokenNumber);
        System.out.println("Fee: Rs." + (consultationFeePaise / 100.0));
        System.out.println("Paid: " + paymentStatus);

        System.out.println("\\nDOCTOR SLOT AND WAITING-LIST ARRAYS");
        for (int i = 0; i < doctors.length; i++) {
            System.out.println(doctors[i]);
            System.out.println("Slots: " + Arrays.toString(timeSlots[i]));
            System.out.println("Queue: " + Arrays.toString(waitingLists[i]));
        }

        // Basic input validation example.
        if (patientId <= 0 || age < 0 || age > 120 || tokenNumber <= 0
                || consultationFeePaise < 0) {
            System.out.println("Invalid input data.");
            return;
        }
        System.out.println("\\nValidation: input values are valid.");
        System.out.println("Type conversion example: String to int using Integer.parseInt(\"21\").");
        System.out.println("Risk: int can overflow for very large IDs/counts; use long when needed.");
        System.out.println("Money risk: double may have rounding errors; store currency as paise (long).");
    }
}
