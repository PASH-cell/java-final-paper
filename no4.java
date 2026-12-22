import java.util.Scanner;

/* ===== (a) Custom class: instance attributes + method using selection statements ===== */
class BankAccount {
    // Instance attributes (encapsulated)
    private String accountNo;
    private String holder;
    private double balance;

    // Constructor
    public BankAccount(String accountNo, String holder, double balance) {
        this.accountNo = accountNo;
        this.holder = holder;
        this.balance = balance;
    }

    public String getAccountNo() { return accountNo; }
    public String getHolder()    { return holder; }
    public double getBalance()   { return balance; }

    // if...else if...else evaluates the input parameter and determines the outcome
    public String withdraw(double amount) {
        if (amount <= 0) {
            return "FAILED: amount must be greater than zero.";
        } else if (amount > balance) {
            return "FAILED: insufficient funds.";
        } else {
            balance -= amount;
            return String.format("SUCCESS: UGX %,.2f withdrawn. New balance: UGX %,.2f", amount, balance);
        }
    }

    public String deposit(double amount) {
        if (amount <= 0) {
            return "FAILED: amount must be greater than zero.";
        }
        balance += amount;
        return String.format("SUCCESS: UGX %,.2f deposited. New balance: UGX %,.2f", amount, balance);
    }

    // Conditional ladder decides the account tier from the balance
    public String getTier() {
        if (balance >= 1000000) {
            return "PREMIUM";
        } else if (balance >= 100000) {
            return "STANDARD";
        } else {
            return "BASIC";
        }
    }

    public void display() {
        System.out.printf("%-8s %-15s %,15.2f  %s%n", accountNo, holder, balance, getTier());
    }
}

public class BankApp {

    /* ===== (b) Traverse the array with a loop and print every record ===== */
    static void displayAll(BankAccount[] accounts) {
        System.out.printf("%-8s %-15s %15s  %s%n", "ACC NO", "HOLDER", "BALANCE (UGX)", "TIER");
        for (int i = 0; i < accounts.length; i++) {
            accounts[i].display();
        }
        System.out.println("Total records: " + accounts.length);
    }

    /* ===== (c) Lookup: returns the matching object, or null if there is no match ===== */
    static BankAccount findAccount(BankAccount[] accounts, String accountNo) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNo().equalsIgnoreCase(accountNo)) {
                return acc;                 // match found
            }
        }
        return null;                        // searched everything: not found
    }

    // Reads a valid number, repeating until the user types one
    static double readAmount(Scanner sc) {
        System.out.print("Enter amount (UGX): ");
        while (!sc.hasNextDouble()) {
            System.out.print("Invalid. Enter a number: ");
            sc.next();
        }
        return sc.nextDouble();
    }

    public static void main(String[] args) {
        // (b) Several objects stored in an array
        BankAccount[] accounts = new BankAccount[4];
        accounts[0] = new BankAccount("A001", "Nakato Sarah", 1500000);
        accounts[1] = new BankAccount("A002", "Okello James", 250000);
        accounts[2] = new BankAccount("A003", "Namuli Grace", 50000);
        accounts[3] = new BankAccount("A004", "Mugisha Peter", 800000);

        Scanner sc = new Scanner(System.in);
        int choice;
        BankAccount acc;

        /* ===== (d) Condition-driven loop: repeats until the user chooses 5 (Exit) ===== */
        do {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. View all accounts");
            System.out.println("2. Search account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            while (!sc.hasNextInt()) {              // reject non-numeric input
                System.out.print("Enter a number from 1 to 5: ");
                sc.next();
            }
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    displayAll(accounts);
                    break;
                case 2:                              // (c) lookup with match / not-found message
                    System.out.print("Enter account number: ");
                    acc = findAccount(accounts, sc.next());
                    if (acc != null) {
                        acc.display();
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;
                case 3:
                    System.out.print("Enter account number: ");
                    acc = findAccount(accounts, sc.next());
                    if (acc == null) {
                        System.out.println("Account not found.");
                    } else {
                        System.out.println(acc.deposit(readAmount(sc)));
                    }
                    break;
                case 4:
                    System.out.print("Enter account number: ");
                    acc = findAccount(accounts, sc.next());
                    if (acc == null) {
                        System.out.println("Account not found.");
                    } else {
                        System.out.println(acc.withdraw(readAmount(sc)));
                    }
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option. Choose 1 to 5.");
            }
        } while (choice != 5);                       // exit condition

        System.out.println("Thank you. Goodbye!");
        sc.close();
    }
}
