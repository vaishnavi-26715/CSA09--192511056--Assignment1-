package service;

import model.Bill;
import model.Patient;

public class BillingService {
    private int nextBillId = 1;

    public Bill generateBill(Patient patient, long amountPaise) {
        return new Bill(nextBillId++, patient, amountPaise);
    }
}
