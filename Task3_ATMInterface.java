import java.util.Scanner;

class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }

        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }
}

public class Task3_ATMInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount(5000);
        int choice;

        do {
            System.out.println("\n===== ATM INTERFACE =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Enter a valid choice: ");
                sc.next();
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println(
                        "Balance: Rs. " + account.getBalance()
                    );
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    if (sc.hasNextDouble()) {
                        double deposit = sc.nextDouble();

                        if (account.deposit(deposit)) {
                            System.out.println("Deposit successful!");
                        } else {
                            System.out.println("Invalid amount!");
                        }
                    } else {
                        System.out.println("Invalid input!");
                        sc.next();
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    if (sc.hasNextDouble()) {
                        double withdraw = sc.nextDouble();

                        if (account.withdraw(withdraw)) {
                            System.out.println("Withdrawal successful!");
                        } else {
                            System.out.println(
                                "Insufficient balance or invalid amount!"
                            );
                        }
                    } else {
                        System.out.println("Invalid input!");
                        sc.next();
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using ATM!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}