package models;

public class ValidationScenario {
    private String testCaseId;
    private String scenario;
    private double amount;
    private ExpectedLedger expected;
;

    public ValidationScenario(String testCaseId, String scenario, double amount, ExpectedLedger expected){
        this.testCaseId=testCaseId;
        this.scenario=scenario;
        this.amount=amount;
        this.expected=expected;

    }

    public String getScenario(){
        return scenario;
    }

    public String getTestCaseId(){
        return testCaseId;
    }

    public double getAmount(){
        return amount;
    }

    public ExpectedLedger getExpected(){
        return expected;
    }


}
