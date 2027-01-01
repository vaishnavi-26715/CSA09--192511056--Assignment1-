package model;

public class Patient {
    private final String id;
    private final String name;
    private final int age;

    public Patient(String id, String name, int age) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("Patient ID cannot be blank.");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Patient name cannot be blank.");
        if (age < 0 || age > 120) throw new IllegalArgumentException("Age must be between 0 and 120.");
        this.id = id.trim();
        this.name = name.trim();
        this.age = age;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
}
