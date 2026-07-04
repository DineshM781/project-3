package ATMSystem;

public class Main {
    public static void main(String[] args) {
        BankAccount userAccount = new BankAccount("ACC12345", "Default User", 5000.0);
        ATM atm = new ATM(userAccount);
        atm.start();
    }
}
