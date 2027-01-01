package model;

public class Bill {
    private final int billId;
    private final Patient patient;
    private final long amountPaise;
    private final String appointmentMode;
    private final boolean subsidised;

    public Bill(int billId, Patient patient, long amountPaise, String appointmentMode, boolean subsidised) {
        if (billId <= 0 || patient == null || amountPaise < 0) {
            throw new IllegalArgumentException("Invalid bill details.");
        }
        this.billId = billId;
        this.patient = patient;
        this.amountPaise = amountPaise;
        this.appointmentMode = appointmentMode;
        this.subsidised = subsidised;
    }

    public int getBillId() { return billId; }
    public long getAmountPaise() { return amountPaise; }
    public String getAppointmentMode() { return appointmentMode; }
    public boolean isSubsidised() { return subsidised; }
}
