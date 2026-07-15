package models;

public class ValidationResult {
    private String ruleName;       // Kis rule ka result hai (e.g., "FeeValidationRule")
    private boolean isPassed;      // true = Match, false = Mismatch
    private String errorMessage;   // Agar fail hua, toh kyu fail hua?

    public ValidationResult(String ruleName, boolean isPassed, String errorMessage) {
        this.ruleName = ruleName;
        this.isPassed = isPassed;
        this.errorMessage = errorMessage;
    }

    public String getRuleName() { return ruleName; }
    public boolean isPassed() { return isPassed; }
    public String getErrorMessage() { return errorMessage; }
}
