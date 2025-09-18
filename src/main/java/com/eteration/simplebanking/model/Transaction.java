package com.eteration.simplebanking.model;

import java.time.Instant;
import java.util.UUID;

public abstract class Transaction {
	private String approvalCode;
    private double amount;
    private Instant date;

    public Transaction() {
        this.date = Instant.now();
        this.approvalCode = UUID.randomUUID().toString();
    }

    public Transaction(double amount) {
        this();
        this.amount = amount;
    }

    public abstract void apply(Account account);

    public String getApprovalCode() {
        return approvalCode;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Instant getDate() {
        return date;
    }

    public String getType() {
        return this.getClass().getSimpleName();
    }
    
    @Override
    public String toString() {
        return getClass().getSimpleName() + "{approvalCode=" + approvalCode
                + ", amount=" + amount
                + ", date=" + date + "}";
    }
}
