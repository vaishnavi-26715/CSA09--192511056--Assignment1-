package application;

import java.time.LocalDateTime;
import model.*;
import service.HealthCentreService;

public class Main {
    private static void printTest(String label, boolean passed) {
        System.out.println((passed ? "[PASS] " : "[FAIL] ") + label);
    }

    private static void expectInvalid(String label, Runnable action) {
        try {
            action.run();
            printTest(label, false);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            printTest(label, true);
            System.out.println("       " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        HealthCentreService centre = new HealthCentreService();
        Doctor doctor = new Doctor(201, "Dr. Kumar", "General Medicine");
        LocalDateTime slot = LocalDateTime.of(2027, 1, 5, 10, 30);

        System.out.println("COMMUNITY HEALTH CENTRE - TASK 10");
        System.out.println("--------------------------------");

        Patient arun = centre.registerPatient("P101", "Arun", 65);
        Patient meena = centre.registerPatient("P102", "Meena", 32);
        printTest("Normal patient registration", centre.getRegisteredPatientCount() == 2);

        expectInvalid("Blank patient ID rejected",
                () -> centre.registerPatient("   ", "Test", 20));
        expectInvalid("Age above 120 rejected",
                () -> centre.registerPatient("P103", "Test", 121));

        Appointment inPerson = centre.bookAppointment(arun, doctor, slot, "IN_PERSON");
        printTest("Normal in-person appointment allocated", inPerson.getToken() == 1);

        expectInvalid("Conflicting doctor appointment rejected",
                () -> centre.bookAppointment(meena, doctor, slot, "TELECONSULT"));

        Appointment tele = centre.bookAppointment(meena, doctor, slot.plusMinutes(30), "TELECONSULT");
        printTest("Tele-consult appointment allocated", tele.getToken() == 2);

        centre.addToWaitingQueue(arun);
        centre.addToWaitingQueue(meena);
        Patient next = centre.callNextPatient();
        printTest("Waiting queue returns first patient", next != null && "P101".equals(next.getId()));
        printTest("Waiting queue returns second patient",
                centre.callNextPatient() != null && centre.callNextPatient() == null);

        Bill standardBill = centre.generateBill(inPerson, false);
        Bill subsidisedTeleBill = centre.generateBill(tele, true);
        printTest("Standard fee is Rs.250", standardBill.getAmountPaise() == 25000L);
        printTest("Eligible tele-consult subsidy is Rs.75", subsidisedTeleBill.getAmountPaise() == 7500L);

        System.out.println("\nAPPOINTMENT AND BILL SUMMARY");
        System.out.println("Token " + inPerson.getToken() + " | " + arun.getName()
                + " | " + inPerson.getMode() + " | Rs." + standardBill.getAmountPaise() / 100.0);
        System.out.println("Token " + tele.getToken() + " | " + meena.getName()
                + " | " + tele.getMode() + " | Rs." + subsidisedTeleBill.getAmountPaise() / 100.0
                + " (subsidised)");

        System.out.println("\nCHANGE IMPACT ANALYSIS");
        System.out.println("Added appointment mode to Appointment.");
        System.out.println("Added mode-based and subsidy-based fee calculation to HealthCentreService.");
        System.out.println("Bill now records appointment mode and subsidy status.");
        System.out.println("Decision: extend the original model rather than redesign it because");
        System.out.println("tele-consultation reuses Patient, Doctor, Appointment and Bill entities.");
        System.out.println("Limitation: in-memory data only; no database, authentication or real video service.");
    }
}
