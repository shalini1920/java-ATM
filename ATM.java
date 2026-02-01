import java.io.*;
import java.util.*;

// User class
class User {
    int accountNumber;
    int pin;
    double balance;

    User(int accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }
}

class ATM {

    ArrayList<User> users = new ArrayList<>();
    ArrayList<String> transactions = new ArrayList<>();
    User currentUser = null;

    Scanner sc = new Scanner(System.in);
    private final double withdrawLimit = 5000;
    private final String FILE_NAME = "users.txt";

    public ATM() {
        loadUsersFromFile();
    }

    // LOAD USERS FROM FILE
    private void loadUsersFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                int acc = Integer.parseInt(data[0]);
                int pin = Integer.parseInt(data[1]);
                double bal = Double.parseDouble(data[2]);
                users.add(new User(acc, pin, bal));
            }
        } catch (IOException e) {
            System.out.println("User file not found!");
        }
    }

    // SAVE USERS TO FILE
    private void saveUsersToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (User u : users) {
                bw.write(u.accountNumber + "," + u.pin + "," + u.balance);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    // LOGIN
    public void start() {
        System.out.println("===== Welcome to ATM =====");

        System.out.print("Enter Account Number: ");
        int acc = sc.nextInt();

        System.out.print("Enter PIN: ");
        int enteredPin = sc.nextInt();

        for (User u : users) {
            if (u.accountNumber == acc && u.pin == enteredPin) {
                currentUser = u;
                System.out.println("Login Successful!");
                menu();
                return;
            }
        }

        System.out.println("Invalid Account Number or PIN!");
    }

    // MENU
    private void menu() {
        while (true) {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Change PIN");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: checkBalance(); break;
                case 2: deposit(); break;
                case 3: withdraw(); break;
                case 4: changePin(); break;
                case 5: showTransactions(); break;
                case 6:
                    saveUsersToFile();
                    System.out.println("Thank you for using ATM!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void checkBalance() {
        System.out.println("Current Balance: ₹" + currentUser.balance);
    }

    private void deposit() {
        System.out.print("Enter amount to deposit: ₹");
        double amount = sc.nextDouble();
        currentUser.balance += amount;
        transactions.add("Deposited ₹" + amount);
        System.out.println("Deposit Successful!");
    }

    private void withdraw() {
        System.out.print("Enter amount to withdraw: ₹");
        double amount = sc.nextDouble();

        if (amount > withdrawLimit) {
            System.out.println("Withdrawal limit exceeded! Max ₹" + withdrawLimit);
        } else if (amount > currentUser.balance) {
            System.out.println("Insufficient Balance!");
        } else {
            currentUser.balance -= amount;
            transactions.add("Withdrawn ₹" + amount);
            System.out.println("Withdrawal Successful!");
        }
    }

    private void changePin() {
        System.out.print("Enter old PIN: ");
        int oldPin = sc.nextInt();

        if (oldPin == currentUser.pin) {
            System.out.print("Enter new PIN: ");
            currentUser.pin = sc.nextInt();
            System.out.println("PIN changed successfully!");
        } else {
            System.out.println("Wrong old PIN!");
        }
    }

    private void showTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            System.out.println("Transaction History:");
            for (String t : transactions) {
                System.out.println(t);
            }
        }
    }

    public static void main(String[] args) {
        ATM atm = new ATM();
        atm.start();
    }
}
