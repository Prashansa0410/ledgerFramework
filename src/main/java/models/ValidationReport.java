package models;

import java.util.List;

public class ValidationReport {
    private String transactionId;
    private boolean overallStatus;           // Kya saare rules pass hue?
    private List<ValidationResult> results;  // Har ek rule ki list

    public ValidationReport(String transactionId, boolean overallStatus, List<ValidationResult> results) {
        this.transactionId = transactionId;
        this.overallStatus = overallStatus;
        this.results = results; // Dependency Injection of list
    }

    public String getTransactionId() { return transactionId; }
    public boolean getOverallStatus() { return overallStatus; }
    public List<ValidationResult> getResults() { return results; }
}
