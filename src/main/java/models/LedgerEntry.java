package models;

import java.time.LocalDateTime;

public class LedgerEntry {
    private String transactionId;   // DB me store hui ID
    private String actualStatus;    // Actual status jo DB me hai
    private double actualFee;       // Kitni fee kati system me
    private LocalDateTime createdAt;// Entry kab bani

    public LedgerEntry(String transactionId, String actualStatus, double actualFee, LocalDateTime createdAt) {
        this.transactionId = transactionId;
        this.actualStatus = actualStatus;
        this.actualFee = actualFee;
        this.createdAt = createdAt;
    }

    public String getTransactionId() { return transactionId; }
    public String getActualStatus() { return actualStatus; }
    public double getActualFee() { return actualFee; }
    public LocalDateTime getCreatedAt() { return createdAt; }}
