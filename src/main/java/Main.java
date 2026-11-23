import bank.Bank;
import bankaccount.BankAccount;

import java.math.BigDecimal;
import java.util.Scanner;


public class Main {
    public static void logInMenu(Bank bank,Scanner userInput){
        BankAccount account = bank.accessBankAccount();
        while (bank.loginCheck()) {
            System.out.println("\n1.Deposit \n2.Withdraw \n3.Transfer \n4.Display Transactions History \n5.Logout");
            int input  = userInput.nextInt();
            userInput.nextLine();
            if (input == 1) {
                System.out.println("What amount do you want to deposit ?");
                while (!userInput.hasNextBigDecimal()) {
                    System.out.println("Invalid Input");
                    userInput.next();
                }
                BigDecimal amount = userInput.nextBigDecimal();
                userInput.nextLine();
                account.deposit(amount);

            }
            else if (input == 2) {
                System.out.println("What amount do you want to withdraw ?");
                while (!userInput.hasNextBigDecimal()) {
                    System.out.println("Invalid Input");
                    userInput.next();
                }
                BigDecimal amount = userInput.nextBigDecimal();
                userInput.nextLine();
                account.withdraw(amount);
            }
            else if (input == 3) {
                System.out.println("Where do you want to Transfer ?");
                String target = userInput.nextLine();
                System.out.println("What  amount do you want to transfer?");
                while (!userInput.hasNextBigDecimal()) {
                    System.out.println("Invalid Input");
                    userInput.next();
                }
                BigDecimal amount = userInput.nextBigDecimal();
                userInput.nextLine();
                bank.forwardingTransfer(target,amount);
            }
            else if (input == 4) {
                account.showTransactionHistory();
            }
            else if (input == 5) {
                bank.logout();
            }
            else {
                System.out.println("Invalid Input");
            }
        }
    }

    public static void main(String[] args) {
        Bank bank = new Bank();

        bank.createUser("Alexander", "123");
        bank.createUser("Julian", "123");

        Scanner userInput = new Scanner(System.in);

        while (!bank.loginCheck()) {
            System.out.println("\n1.Login \n2.Create Account");
            int input  = userInput.nextInt();
            userInput.nextLine();

            if ( input == 1) {
                System.out.println("Pls give us an Account name");
                String name = userInput.nextLine();
                System.out.println("Pls give the Password");
                String password = userInput.nextLine();
                bank.login(name,password);
                if (bank.loginCheck()) {
                    logInMenu(bank,userInput);
                } else {
                    System.out.println("Failed to login");
                }
            } else if(input == 2) {
                System.out.println("Pls give us an Account name");
                String name = userInput.nextLine();
                System.out.println("Pls give the Password");
                String password = userInput.nextLine();
                bank.createUser(name,password);
                System.out.println("New User Created");
            }
            else {
                System.out.println("Invalid Input");
                userInput.next();
            }
        }
    }
}