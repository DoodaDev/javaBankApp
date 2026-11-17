package bankaccount;

import transaction.Transaction;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.UUID;

public class BankAccount {
    private final String accountNumber;
    private BigDecimal balance;
    private ArrayList<Transaction> transactions;

    public BankAccount() {
        this.accountNumber = UUID.randomUUID().toString();
        this.balance = new BigDecimal("0.00");
        this.transactions = new ArrayList<>();
    }

    public BigDecimal getBalance(){
        return this.balance;
    }

    public String getAccountNumber(){
        return this.accountNumber;
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public void deposit(BigDecimal amount){
        deposit(amount, Transaction.TransactionType.DEPOSIT);
    };

    public void deposit(BigDecimal amount, Transaction.TransactionType type){
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Amount must be a Value Higher then zero.");
        }  else if (amount.scale() > 2) {
            System.out.println("Amount cannot have more than to Decimal Places.");
        }
        else  {
            Transaction transaction = new Transaction(amount);
            transaction.setTransferType(type);
            this.transactions.add(transaction);
            this.balance = this.balance.add(amount);
        }
    }

    public boolean withdraw(BigDecimal amount){
       return withdraw(amount, Transaction.TransactionType.WITHDRAW);
    };

    public boolean withdraw(BigDecimal amount, Transaction.TransactionType type){
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Amount must be a Value Higher then zero");
            return false;
        }
        if (amount.scale() > 2) {
            System.out.println("Amount cannot have more than 2 Decimal Places");
            return false;
        }
        if (this.balance.compareTo(amount) >= 0) {
            Transaction transaction = new Transaction(amount);
            transaction.setTransferType(type);
            this.transactions.add(transaction);
            this.balance = this.balance.subtract(amount);
            return true;
        } else {
            System.out.println("Insufficient Balance, cant withdraw given amount");
            return false;
        }
    };

    public void showTransactionHistory(){
        if (this.transactions.isEmpty()) {
            System.out.println("No Transaction History on this Account");
        } else {
            for (Transaction item: this.transactions){
                System.out.println("Transactions Date: " + item.getTime() + " Amount: " + item.getAmount() + " Description: " + item.getDescription());
            }
        }
    };
}