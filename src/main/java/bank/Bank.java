package bank;

import bankaccount.BankAccount;
import transaction.Transaction;
import user.User;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Bank {
    private ArrayList<User> users;
    private  User loggedUser;

    public Bank(){
        loggedUser = null;
        users = new ArrayList<>();
    }

    public User getLoggedUser() {
        return this.loggedUser;
    }

    public BankAccount createUser(String name, String password){
        BankAccount newAccount = new BankAccount();
        User newUser = new User(name, password, newAccount);
        users.add(newUser);
        return newAccount;
    }

    public void login(String name,String password){
        User target = this.findUser(name);
        if(target == null){
            System.out.println("No User Found");
            return ;
        } else if (!(target.getPassword().equals(password))) {
            System.out.println("Invalid Password");
            return;
        }
        this.loggedUser = target;
        System.out.println("Logged in !");
    };

    public BankAccount accessBankAccount() {
        if (loggedUser == null){
            System.out.println("Can´t access account, no user logged in");
            return null;
        }
      return loggedUser.getBankAccount();

    };

    public void logout() {
        this.loggedUser = null;
        System.out.println("Logged out!");
    };

    public boolean loginCheck() {
        return this.loggedUser != null;
    }

    public  User findUser(String queryString){
        User result = null;
        for (int index = 0; index < users.size(); index++){
            if(users.get(index).getName().equals(queryString)){
                result = users.get(index);
            }
        }
        return result;
    };

    public void forwardingTransfer(String destinationAccount, BigDecimal amount) {
        User source = this.getLoggedUser();
        User destination = this.findUser(destinationAccount);
        if(destination == null)  {
            System.out.println("Transaction failed, destination Account not found");
        }  else if (source == null){
            System.out.println("Transaction failed, no user is logged in");
        }
        else if(destination == source) {
            System.out.println("Transaction failed, cant transfer to self");
        } else if (!source.getBankAccount().transferTo(amount,destination.getBankAccount())){
            System.out.println("Transaction could not be completed.");
        }
    }
}