package user;

import bankaccount.BankAccount;

public class User {
    private final String name;
    private final String password;
    private final BankAccount bankaccount;

    public User(String name, String password, BankAccount  bankaccount) {
        this.name = name;
        this.password = password;
        this.bankaccount = bankaccount;
    }
    public String getName(){
        return this.name;
    }

    public String getPassword() {
        return this.password;
    }

    public BankAccount getBankAccount(){
        return this.bankaccount;
    }

}