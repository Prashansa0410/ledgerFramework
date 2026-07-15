package repository;

import models.ValidationContext;
import models.ValidationResult;

public interface ValidationRule {
    ValidationResult validate(ValidationContext context);

}
