import java.util.ArrayList;
import java.util.Scanner;

class ATM {

    private float balance;
    private ArrayList<String> transactionHistory = new ArrayList<>();

    public void showHistory() {
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            System.out.println("\n--- Transaction History ---");
            for (String t : transactionHistory) {
                System.out.println(t);
            }
        }
    }

    public void deposit(float amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than 0.");
        } else {
            balance += amount;
            transactionHistory.add("Deposited: " + amount);
            System.out.println("Amount deposited successfully.");
        }
    }

    public void withdraw(float amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else {
            balance -= amount;
            transactionHistory.add("Withdrawn: " + amount);
            System.out.println("Amount withdrawn successfully.");
        }
    }

    public void transfer(float amount, String receiver) {
        if (amount > balance) {
            System.out.println("Insufficient balance for transfer.");
        } else if (amount <= 0) {
            System.out.println("Invalid transfer amount.");
        } else {
            balance -= amount;
            transactionHistory.add("Transferred: " + amount + " to " + receiver);
            System.out.println("Amount transferred successfully.");
        }
    }

    public float getBalance() {
        return balance;
    }
}

public class Main{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String userId = "user123";
        String userPin = "1234";

        System.out.println("Enter User ID:");
        String id = sc.nextLine();

        System.out.println("Enter PIN:");
        String pin = sc.nextLine();

        if (!id.equals(userId) || !pin.equals(userPin)) {
            System.out.println("Invalid login details. Try again!");
            return;
        }

        ATM atm = new ATM();
        int choice;

        do {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    atm.showHistory();
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    float w = sc.nextFloat();
                    atm.withdraw(w);
                    break;

                case 3:
                    System.out.print("Enter amount to deposit: ");
                    float d = sc.nextFloat();
                    atm.deposit(d);
                    break;

                case 4:
                    System.out.print("Enter amount to transfer: ");
                    float t = sc.nextFloat();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter receiver name: ");
                    String r = sc.nextLine();
                    atm.transfer(t, r);
                    break;

                case 5:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while(choice != 5);

        sc.close();
    }
}