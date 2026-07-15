package repository;

import models.LedgerEntry;

public interface LedgerRepository {
    LedgerEntry fetchRecord(String transactionID);
}
