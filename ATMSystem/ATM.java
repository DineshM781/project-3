package ATMSystem;

import java.util.Scanner;

public class ATM {
    private BankAccount account;
    private Scanner scanner;

    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("Welcome to ATM System");
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getValidIntegerInput("Enter Choice : ");
            switch (choice) {
                case 1:
                    handleDeposit();
                    break;
                case 2:
                    handleWithdraw();
                    break;
                case 3:
                    checkBalance();
                    break;
                case 4:
                    System.out.println("\nThank you for using the ATM System.");
                    running = false;
                    break;
                default:
                    System.out.println("\nInvalid menu option. Please select an option from 1 to 4.");
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n===============================");
        System.out.println("          ATM SYSTEM");
        System.out.println("===============================");
        System.out.println("1. Deposit Money");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit\n");
    }

    private void handleDeposit() {
        double amount = getValidPositiveDoubleInput("\nEnter Deposit Amount :\n");
        if (account.deposit(amount)) {
            System.out.println("\nDeposit Successful\n");
            System.out.println("Current Balance : " + account.getBalance());
        }
    }

    private void handleWithdraw() {
        double amount = getValidPositiveDoubleInput("\nEnter Withdraw Amount :\n");
        if (account.getBalance() >= amount) {
            if (account.withdraw(amount)) {
                System.out.println("\nWithdrawal Successful\n");
                System.out.println("Current Balance : " + account.getBalance());
            }
        } else {
            System.out.println("\nInsufficient Balance");
        }
    }

    private void checkBalance() {
        System.out.println("\nCurrent Balance : " + account.getBalance());
    }

    private int getValidIntegerInput(String prompt) {
        int input = -1;
        boolean valid = false;
        while (!valid) {
            System.out.print(prompt);
            try {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    System.out.println("\nInput cannot be empty. Please enter a number.\n");
                    continue;
                }
                input = Integer.parseInt(line);
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("\nInvalid input. Please enter a valid number.\n");
            }
        }
        return input;
    }

    private double getValidPositiveDoubleInput(String prompt) {
        double input = -1;
        boolean valid = false;
        while (!valid) {
            System.out.print(prompt);
            try {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    System.out.println("\nInput cannot be empty. Please enter a number.\n");
                    continue;
                }
                input = Double.parseDouble(line);
                if (input <= 0) {
                    System.out.println("\nAmount must be greater than zero.\n");
                } else {
                    valid = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("\nInvalid input. Please enter a valid number.\n");
            }
        }
        return input;
    }
}
