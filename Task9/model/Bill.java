package model;

public class Bill {
    private final int billId;
    private final Patient patient;
    private final long amountPaise;
    private boolean paid;

    public Bill(int billId, Patient patient, long amountPaise) {
        if (billId <= 0) throw new IllegalArgumentException("Bill ID must be positive.");
        if (patient == null) throw new IllegalArgumentException("Patient is required.");
        if (amountPaise < 0) throw new IllegalArgumentException("Fee cannot be negative.");
        this.billId = billId;
        this.patient = patient;
        this.amountPaise = amountPaise;
        this.paid = false;
    }

    public int getBillId() { return billId; }
    public Patient getPatient() { return patient; }
    public long getAmountPaise() { return amountPaise; }
    public boolean isPaid() { return paid; }
    public void markPaid() { paid = true; }
}
