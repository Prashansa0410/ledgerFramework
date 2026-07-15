package models;

public class ExpectedLedger {
    private String expectedStatus;
    private double expectedFee;

    public ExpectedLedger(String expectedStatus, double expectedFee){
        this.expectedFee=expectedFee;
        this.expectedStatus=expectedStatus;
    }

    public double getExpectedfee() {
        return expectedFee;
    }
    public String getExpectedStatus(){
        return expectedStatus;
    }
}
