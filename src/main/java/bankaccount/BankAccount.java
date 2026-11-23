package bankaccount;

import bank.Bank;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import transaction.Transaction;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.UUID;

public class BankAccount {
    private final Logger logger = LoggerFactory.getLogger(BankAccount.class);
    private final String accountNumber;
    private BigDecimal balance;
    private final ArrayList<Transaction> transactions;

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
    }

    public void deposit(BigDecimal amount, Transaction.TransactionType type){
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            logger.error("Amount must be a Value Higher then zero.");
        }  else if (amount.scale() > 2) {
            logger.error("Amount cannot have more than to Decimal Places.");
        } else if (type != Transaction.TransactionType.DEPOSIT) {
            logger.error("Invalid Transaction Type was given to Deposit");
        } else  {
            Transaction transaction = new Transaction(amount);
            transaction.setTransferType(type);
            this.transactions.add(transaction);
            this.balance = this.balance.add(amount);
        }
    }

    public boolean withdraw(BigDecimal amount){
       return withdraw(amount, Transaction.TransactionType.WITHDRAW);
    }

    public boolean withdraw(BigDecimal amount, Transaction.TransactionType type){
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            logger.error("Amount must be a Value higher than Zero");
            return false;
        } else if (type != Transaction.TransactionType.WITHDRAW) {
            logger.error("Invalid Transaction Type was given to Withdraw");
            return false;
        }
        if (amount.scale() > 2) {
            logger.error("Amount cannot have more than 2 Decimal Places");
            return false;
        }
        if (this.balance.compareTo(amount) >= 0) {
            Transaction transaction = new Transaction(amount);
            transaction.setTransferType(type);
            this.transactions.add(transaction);
            this.balance = this.balance.subtract(amount);
            return true;
        } else {
            logger.error("Insufficient Balance, cant withdraw given amount");
            return false;
        }
    }

    public boolean transferTo(BigDecimal amount,BankAccount destination){
           if(!this.withdraw(amount, Transaction.TransactionType.TRANSFERSOURCE) ){
            if (amount.compareTo(BigDecimal.ZERO) <= 0.0) {
                System.out.println("Transaction canceled, invalid amount");
                return false;
            } else if (amount.scale() > 2) {
                System.out.println("Amount cannot have more than to Decimal Places.");
                return false;
            } else  {
                System.out.println("Transaction canceled, insufficient funds");
                return false;
            }
        } else {
            destination.deposit(amount, Transaction.TransactionType.TRANSFERDESTINATION);
            System.out.println("Transaction successfully deposited Transfered ");
            return  true;
        }
    }

    public void showTransactionHistory(){
        if (this.transactions.isEmpty()) {
            logger.warn("No Transaction History on this Account");
        } else {
            for (Transaction item: this.transactions){
                logger.info("Transactions Date:  {}  Amount: {} Description: {}",
                        item.getTime(),item.getAmount(),item.getDescription());
            }
        }
    }
}