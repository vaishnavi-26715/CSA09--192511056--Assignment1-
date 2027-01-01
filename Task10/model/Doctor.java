package model;

public class Doctor {
    private final int id;
    private final String name;
    private final String specialization;

    public Doctor(int id, String name, String specialization) {
        if (id <= 0 || name == null || name.trim().isEmpty()
                || specialization == null || specialization.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid doctor details.");
        }
        this.id = id;
        this.name = name.trim();
        this.specialization = specialization.trim();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
}
