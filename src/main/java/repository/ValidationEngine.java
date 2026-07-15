package repository;

import java.util.List;

public class ValidationEngine {
    protected List<ValidationRule> rules;

    public ValidationEngine(List<ValidationRule> rules) {
        this.rules = rules;
    }
}
