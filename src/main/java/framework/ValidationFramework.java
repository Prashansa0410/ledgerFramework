package framework;

import config.ScenarioLoader;
import models.TransactionExecutor;
import repository.LedgerRepository;
import repository.ValidationEngine;

public class ValidationFramework {
    private final ScenarioLoader scenarioLoader;
    private final TransactionExecutor transactionExecutor;
    private final LedgerRepository ledgerRepository;
    private final ValidationEngine validationEngine;

    public ValidationFramework(ScenarioLoader scenarioLoader, TransactionExecutor transactionExecutor, LedgerRepository ledgerRepository,ValidationEngine validationEngine) {
        this.scenarioLoader = scenarioLoader;
        this.transactionExecutor = transactionExecutor;
        this.ledgerRepository = ledgerRepository;
        this.validationEngine=validationEngine;
    }
}
