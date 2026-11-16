package bankaccount;

import transaction.Transaction;
import java.util.ArrayList;
import java.util.UUID;

public class BankAccount {
    private String accountNumber;
    private double balance;
    private ArrayList<Transaction> transactions;

    public BankAccount() {
        this.accountNumber = UUID.randomUUID().toString();
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }

    public double getBalance(){
        return this.balance;
    }

    public String getAccountNumber(){
        return this.accountNumber;
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public void deposit(double amount){
        deposit(amount, Transaction.TransactionType.DEPOSIT);
    };

    public void deposit(double amount, Transaction.TransactionType type){
        if (amount <= 0.0) {
            System.out.println("Amount must be a Value Higher then zero");
        }
        else  {
            Transaction transaction = new Transaction(amount);
            transaction.setTransferType(type);
            this.transactions.add(transaction);
            this.balance = this.balance + amount;
        }
    }

    public boolean withdraw(double amount){
       return withdraw(amount, Transaction.TransactionType.WITHDRAW);
    };

    public boolean withdraw(double amount, Transaction.TransactionType type){
        if (amount <= 0.0) {
            System.out.println("Amount must be a Value Higher then zero");
            return false;
        }
        if (this.balance >= amount) {
            Transaction transaction = new Transaction(amount);
            transaction.setTransferType(type);
            this.transactions.add(transaction);
            this.balance = this.balance - amount;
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