import java.util.Scanner;

public class SmartKioskCheckout {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double DISCOUNT_RATE = 0.12;

        // (i) Menu and switch-case package selection
        System.out.println("===== SMART KIOSK =====");
        System.out.println("1. Data Bundle  - UGX 5,000");
        System.out.println("2. Voice Combo  - UGX 10,000");
        System.out.println("3. Fiber Top-Up - UGX 25,000");
        System.out.print("Select package: ");
        int choice = sc.nextInt();

        String packageName = "";
        double price = 0;

        switch (choice) {
            case 1:
                packageName = "Data Bundle";
                price = 5000;
                break;
            case 2:
                packageName = "Voice Combo";
                price = 10000;
                break;
            case 3:
                packageName = "Fiber Top-Up";
                price = 25000;
                break;
            default:
                System.out.println("Invalid choice. Exiting...");
                sc.close();
                return;                      // exit the program
        }

        // (ii) Verification status and wallet balance
        System.out.print("Verified student? (true/false): ");
        boolean isVerified = sc.nextBoolean();
        System.out.print("Enter wallet balance (UGX): ");
        double balance = sc.nextDouble();

        // (iii) Nested if: discount only if verified AND price >= 10,000
        double payable = price;
        if (isVerified) {
            if (price >= 10000) {
                payable = price - (price * DISCOUNT_RATE);
                System.out.println("12% student discount applied.");
            }
        }

        System.out.printf("%nPackage: %s%nPrice:   UGX %,.2f%nPayable: UGX %,.2f%n",
                          packageName, price, payable);

        // (iv) if...else: deduct from wallet or warn
        if (balance >= payable) {
            balance -= payable;
            System.out.printf("Payment successful. New wallet balance: UGX %,.2f%n", balance);
        } else {
            System.out.printf("Insufficient funds. You need UGX %,.2f more.%n", payable - balance);
        }

        sc.close();
    }
}
