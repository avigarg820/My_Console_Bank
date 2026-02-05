package domain;

import java.time.LocalDateTime;

public class Trasactions {
    private String transactionId;
    private String accountNumber;
    private Double amount;
    private LocalDateTime timestamp;
    private String note;
    private TransactionType transactionType;  // using datatype enum for hard-coded values of transaction

    public Trasactions(String transactionId, String accountNumber, Double amount, LocalDateTime timestamp, String note, TransactionType transactionType) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.timestamp = timestamp;
        this.note = note;
        this.transactionType = transactionType;
    }
}
