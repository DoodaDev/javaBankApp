package transaction;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transaction {
    private final LocalDate time;
    private final BigDecimal amount;
    private String description;
    public enum TransactionType {
        WITHDRAW,
        DEPOSIT,
        TRANSFERSOURCE,
        TRANSFERDESTINATION,
        INVALID
    }
    private TransactionType currentType = TransactionType.INVALID;

    public Transaction(BigDecimal amount){
        this.time = LocalDate.now();
        this.amount = amount;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public String getDescription() {
        return this.description;
    }

    public TransactionType getCurrentType() {
        return currentType;
    }

    public LocalDate getTime() {
        return this.time;
    }

    public void setDescription() {
        switch (this.currentType) {
            case INVALID:
                this.description = "No Transfertype was Set";
                break;
            case DEPOSIT:
                this.description = "Deposit of " + this.amount;
                break;
            case WITHDRAW:
                this.description = "Withdrawing " + this.amount;
                break;
            case TRANSFERSOURCE:
                this.description = "Transfering " + this.amount;
                break;
            case TRANSFERDESTINATION:
                this.description = this.amount + " was tranfered to your Account";
                break;
            default:
                this.description = "No valid Transfertype was Set";

        }
    }

    public void setTransferType(TransactionType newType) {
        this.currentType = newType;
        setDescription();
    }
}
