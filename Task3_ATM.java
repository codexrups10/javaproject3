import java.util.Scanner;

public class Task3_ATM {
    static double balance = 1000.0; 

    // Method to check balance
    static void checkBalance() {
        System.out.println("Your current balance is: ₹" + balance);
    }

    // Method to deposit amount
    static void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("₹" + amount + " deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Method to withdraw amount
    static void withdraw(double amount) {
        if (amount > 0) {
            if (amount <= balance) {
                balance = balance - amount;
                System.out.println("₹" + amount + " withdrawn successfully.");
            } else {
                System.out.println("Insufficient balance.");
            }
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;
        double amount;

        System.out.println("----- Welcome to Simple ATM -----");

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Withdraw Amount");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            if (choice == 1) {
                checkBalance();
            } else if (choice == 2) {
                System.out.print("Enter amount to deposit: ₹");
                amount = input.nextDouble();
                deposit(amount);
            } else if (choice == 3) {
                System.out.print("Enter amount to withdraw: ₹");
                amount = input.nextDouble();
                withdraw(amount);
            } else if (choice == 4) {
                System.out.println("Thank you for using the ATM. Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        input.close();
    }
}
