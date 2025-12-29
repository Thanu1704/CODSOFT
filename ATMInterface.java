import java.util.Scanner;

class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double openingBalance) {
        this.accountHolder = accountHolder;
        this.balance = openingBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }

    @Override
    public String toString() {
        return "Account holder: " + accountHolder + ", Balance: " + balance;
    }
}

class ATM {
    private BankAccount connectedAccount;
    private Scanner scanner;

    public ATM(BankAccount account) {
        this.connectedAccount = account;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int choice;
        do {
            showMenu();
            while (!scanner.hasNextInt()) {
                System.out.println("Enter a valid option number.");
                scanner.next();
            }
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> handleWithdraw();
                case 2 -> handleDeposit();
                case 3 -> showBalance();
                case 4 -> System.out.println("Exiting ATM. Thank you.");
                default -> System.out.println("Invalid option. Try again.");
            }
        } while (choice != 4);
    }

    private void showMenu() {
        System.out.println("=== ATM MENU ===");
        System.out.println("1. Withdraw");
        System.out.println("2. Deposit");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }

    private void handleWithdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = readPositiveAmount();
        connectedAccount.withdraw(amount);
    }

    private void handleDeposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = readPositiveAmount();
        connectedAccount.deposit(amount);
    }

    private void showBalance() {
        System.out.println("Current balance: " + connectedAccount.getBalance());
    }

    private double readPositiveAmount() {
        double amount;
        while (true) {
            if (!scanner.hasNextDouble()) {
                System.out.print("Enter a valid numeric amount: ");
                scanner.next();
                continue;
            }
            amount = scanner.nextDouble();
            if (amount <= 0) {
                System.out.print("Amount must be positive. Enter again: ");
            } else {
                break;
            }
        }
        return amount;
    }
}

public class ATMInterface {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Demo User", 5000.0);
        ATM atm = new ATM(account);
        atm.start();
    }
}