package models;

public class ValidationContext {
private final String transactionID;
private final ExpectedLedger expectedLedger;
private final LedgerEntry actualLedger;
private final String metadata;
private final long executionTime;


    public LedgerEntry getActualLedger() {
        return actualLedger;
    }

    public String getMetadata() {
        return metadata;
    }

    public long getExecutionTime() {
        return executionTime;
    }

    public ValidationContext(String transactionID, ExpectedLedger expectedLedger, LedgerEntry actualLedger, String metadata, long executionTime) {
        this.transactionID = transactionID;
        this.expectedLedger = expectedLedger;
        this.actualLedger = actualLedger;
        this.metadata = metadata;
        this.executionTime = executionTime;
    }

    public String getTransactionID(){
        return transactionID;
    }

    public ExpectedLedger getExpectedLedger(){
        return expectedLedger;
    }


}
