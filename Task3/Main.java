import java.util.*;

/*
 * TASK 3: Develop the Decision and Iteration Logic
 * Implements appointment-slot allocation and priority queue selection.
 */
public class Main {
    static String allocateNextSlot(String[] slots, boolean[] booked) {
        if (slots == null || booked == null || slots.length != booked.length) {
            return null;
        }

        for (int i = 0; i < slots.length; i++) {
            if (slots[i] == null || slots[i].isBlank()) {
                continue; // skip invalid/empty slot
            }
            if (!booked[i]) {
                booked[i] = true;
                return slots[i]; // stop after allocating the first free slot
            }
        }
        return null; // no available slot
    }

    static class PatientEntry {
        String patientName;
        int priority; // 1 = emergency, 2 = appointment, 3 = walk-in
        int arrivalOrder;

        PatientEntry(String patientName, int priority, int arrivalOrder) {
            this.patientName = patientName;
            this.priority = priority;
            this.arrivalOrder = arrivalOrder;
        }
    }

    static PatientEntry selectNextPatient(List<PatientEntry> queue) {
        if (queue == null || queue.isEmpty()) {
            return null;
        }

        // Lowest priority number first; arrival order breaks ties.
        int bestIndex = 0;
        for (int i = 1; i < queue.size(); i++) {
            PatientEntry current = queue.get(i);
            PatientEntry best = queue.get(bestIndex);
            if (current.priority < best.priority ||
                    (current.priority == best.priority
                            && current.arrivalOrder < best.arrivalOrder)) {
                bestIndex = i;
            }
        }
        return queue.remove(bestIndex);
    }

    public static void main(String[] args) {
        String[] slots = {"09:00", "09:30", "10:00"};
        boolean[] booked = {true, false, false};

        String allocated = allocateNextSlot(slots, booked);
        if (allocated == null) {
            System.out.println("No slot available. Add patient to waiting list.");
        } else {
            System.out.println("Allocated appointment slot: " + allocated);
        }

        List<PatientEntry> waitingQueue = new ArrayList<>();
        waitingQueue.add(new PatientEntry("Arun", 3, 1));
        waitingQueue.add(new PatientEntry("Meena", 1, 2));
        waitingQueue.add(new PatientEntry("Ravi", 2, 3));

        PatientEntry next = selectNextPatient(waitingQueue);
        if (next == null) {
            System.out.println("Waiting queue is empty.");
        } else {
            System.out.println("Next patient: " + next.patientName);
        }

        System.out.println("\\nControl statements:");
        System.out.println("if-else: handles slot found/not found and queue empty/not empty.");
        System.out.println("switch: can handle appointment status values such as BOOKED/CANCELLED.");
        System.out.println("break: exits a loop or switch when the required item is found.");
        System.out.println("continue: skips an invalid slot and checks the next slot.");
        System.out.println("return: exits a method with its result or null.");
        System.out.println("Boundary cases: empty arrays, all slots booked, null entries and empty queue.");
    }
}
