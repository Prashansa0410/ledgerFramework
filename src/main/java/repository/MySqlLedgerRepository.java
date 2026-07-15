package repository;

import models.LedgerEntry;

import java.time.LocalDateTime;

public class MySqlLedgerRepository implements LedgerRepository{

    @Override
    public LedgerEntry fetchRecord(String transactionID) {
        System.out.println("Connecting to MySQL Database...");
        System.out.println("Executing SQL: SELECT * FROM ledger WHERE tx_id = " + transactionID);

        // Real logic to parse ResultSet goes here. We return a mock POJO.
        // Assume database returned actual fee as 2.50 and status as 'COMPLETED'
        return new LedgerEntry(transactionID, "COMPLETED", 2.50, LocalDateTime.now());
    }
}
