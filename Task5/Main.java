import java.util.*;

/*
 * TASK 5: Apply Static Members and Object Life Cycle
 */
public class Main {
    static class HealthCentre {
        private static int nextToken = 1;
        private static int registeredPatientCount = 0;

        private final String branchName;

        HealthCentre(String branchName) {
            if (branchName == null || branchName.isBlank()) {
                throw new IllegalArgumentException("Branch name is required");
            }
            this.branchName = branchName;
        }

        static synchronized int generateToken() {
            return nextToken++;
        }

        static synchronized void patientRegistered() {
            registeredPatientCount++;
        }

        static int getRegisteredPatientCount() {
            return registeredPatientCount;
        }

        String getBranchName() {
            return branchName;
        }
    }

    static class Patient {
        int patientId;
        String name;

        Patient(int patientId, String name) {
            this.patientId = patientId;
            this.name = name;
            HealthCentre.patientRegistered();
        }
    }

    public static void main(String[] args) {
        HealthCentre branchA = new HealthCentre("Chennai Central");
        HealthCentre branchB = new HealthCentre("Tambaram");

        Patient p1 = new Patient(101, "Arun");
        Patient p2 = new Patient(102, "Meena");

        int tokenA = HealthCentre.generateToken();
        int tokenB = HealthCentre.generateToken();

        System.out.println(branchA.getBranchName() + " token: " + tokenA);
        System.out.println(branchB.getBranchName() + " token: " + tokenB);
        System.out.println("Registered patients: "
                + HealthCentre.getRegisteredPatientCount());

        Patient temporary = new Patient(103, "Temporary");
        temporary = null; // object may now be eligible for garbage collection
        System.out.println("Temporary reference cleared.");
    }
}

/*
 * Static members belong to the class and are shared by all its objects.
 * Limit: one static token counter is shared across branches, not separated by branch.
 * A real multi-branch application should use a branch-specific counter and persistent
 * database transaction/sequence. Static values reset when the application restarts
 * and are not suitable as the only source of permanent records.
 *
 * Life cycle: object is created with new; references point to it; when no reachable
 * reference remains, it becomes eligible for garbage collection. Collection timing
 * is decided by the JVM and cannot be guaranteed by calling System.gc().
 */
