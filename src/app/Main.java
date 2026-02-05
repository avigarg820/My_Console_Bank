package app;

import service.BankService;
import service.imp.ConsoleBankServiceImpl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankService bankservice  =  new ConsoleBankServiceImpl();
        boolean repeat = true; // to enable while loop for repeated oerations
        System.out.println("----Welcome to Console Bank Application---");
        while(repeat){
            System.out.println("""
                
                What Would You like to do today?
                1). Open Account
                2). Deposit
                3). Withdraw
                4). Transfer
                5). Account Statement
                6). List Accounts
                7). Search Accounts By customer Name
                0). Exit/ Home Screen
                 """);
            System.out.println("Choose one option:");
            String choice = scanner.nextLine().trim(); // *used Scanner here as choice from line 7
            System.out.println("You chose "+ choice);

            /**
             * After selecting option we want to do something so switch...used
             * and now we have to find a way to define trasactions, account, customer details
             * --- Now again to switch statements, for now we only define methods but with no definition.
             */

            switch (choice){
                case "1" -> openAccount(scanner, bankservice);
                case "2" -> deposit(scanner);
                case "3" -> withdraw(scanner);
                case "4" -> transfer(scanner);
                case "5" -> statement(scanner);
                case "6" -> listAccounts(scanner, bankservice);
                case "7" -> searchAccount(scanner);
                case "0" -> repeat = false;
            }
        }
    }

    private static void openAccount(Scanner scanner, BankService bankservice) {
        System.out.println("Customer Name: ");
        String name = scanner.nextLine().trim();

        System.out.println("Customer Email: ");
        String email = scanner.nextLine().trim();

        System.out.println("Account Type(SAVINGS/ CURRENT): ");
        String accountType = scanner.nextLine().trim();

        System.out.println("Initial Deposit (Optional/ Press ZERO for 0): ");
        String amountStr = scanner.nextLine().trim();// string as input is taken in string form from console
        Double intialAmount = Double.valueOf(amountStr);
        /*
         * We have tried to call the open account functionality from implemented class (line no 11,50,64)
        */  
        String acc =bankservice.openAccount(name, email, accountType);
        System.out.println("Account opened with no: " + acc);
    }

    private static void deposit(Scanner scanner, BankService bankservice) {
        System.out.println("Account Number: ");
        String accountNumber = scanner.nextLine().trim();
        System.out.println("Amount to Deposit: ");
        Double amount = Double.valueOf(scanner.nextLine().trim());
        bankservice.deposit(accountNumber, amount, "Deposit");
        System.out.println("Succefully Deposited");
    }

    private static void withdraw(Scanner scanner) {
    }

    private static void transfer(Scanner scanner) {
    }

    private static void statement(Scanner scanner) {
    }

    private static void listAccounts(Scanner scanner, BankService bankservice) {
        System.out.println("Uploading Accounts List....................");
        System.out.println("....................");
        bankservice.listAccounts().forEach(a ->{
            System.out.println(a.getAccountNumber() + " | " + a.getAccountType()+ " | "+ a.getBalance());
        });
    }

    private static void searchAccount(Scanner scanner) {
    }


}
