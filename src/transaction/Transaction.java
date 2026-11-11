package transaction;

import java.time.LocalDate;

public class Transaction {
    private LocalDate time;
    private double amount;
    private String description;
    public enum transactionType {
        WITHDRAW,
        DEPOSIT,
        TRANSFER
    }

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
        if(this.transferType.equals("widrawel")){
            this.description = "Withdrawel of" + this.amount;
        } else if (this.transferType.equals("deposit")) {
            this.description = "Deposit of" + this.amount;
        } else if (this.transferType.equals("transferSource")){
            this.description = "Transfer of" + this.amount;
        }  else if (this.transferType.equals("transferDestination")){
            this.description = + this.amount + " was transfered to your Account";
        } else {
            this.description = "Invalid Transfertype was given";
        }

        switch () {

        }
    }

    public void setTransferType(String transferType) {
        this.transferType = transferType;
        setDescription();
    }
}
