import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long balance = 1000;

        System.out.println("ATM Simulator");
        while (true) {
            System.out.println("\n1. Check balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            if (!input.hasNextLine()) break;
            String choice = input.nextLine().trim();

            if (choice.equals("4")) {
                System.out.println("Thank you!");
                break;
            }
            if (choice.equals("1")) {
                System.out.println("Balance: Rs. " + balance);
                continue;
            }
            if (!choice.equals("2") && !choice.equals("3")) {
                System.out.println("Choose a number from 1 to 4.");
                continue;
            }

            System.out.print("Enter amount in whole rupees: ");
            if (!input.hasNextLine()) break;
            int amount;
            try {
                amount = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid whole number.");
                continue;
            }

            if (amount <= 0) {
                System.out.println("Amount must be positive.");
            } else if (choice.equals("2")) {
                balance += amount;
                System.out.println("Deposited Rs. " + amount);
            } else if (amount > balance) {
                System.out.println("Insufficient balance.");
            } else {
                balance -= amount;
                System.out.println("Withdrew Rs. " + amount);
            }
            System.out.println("Balance: Rs. " + balance);
        }
        input.close();
    }
}
