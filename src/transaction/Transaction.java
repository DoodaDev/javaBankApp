package transaction;

import java.time.LocalDate;

public class Transaction {
    private LocalDate time;
    private double amount;
    private String description;
    public enum transactionTypes {
        WITHDRAW,
        DEPOSIT,
        TRANSFERSOURCE,
        TRANSFERDESTINATION,
        INVALID
    }
    private transactionTypes currentType = transactionTypes.INVALID;

    public Transaction(double amount,String description){
        this.time = LocalDate.now();
        this.amount = amount;
        this.description = description;
    }

    public double getAmount() {
        return this.amount;
    }

    public String getDescription() {
        return this.description;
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

    public void setTransferType(transactionTypes newType) {
        this.currentType = newType;
        setDescription();
    }
}
