import java.io.*;
import java.util.*;

class Account {
    String accountNumber;
    String name;
    String type;
    double balance;

    public Account(String accountNumber, String name, String type, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.type = type;
        this.balance = balance;
    }

    public String toFileString() {
        return accountNumber + "," + name + "," + type + "," + balance;
    }

    public static Account fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length == 4) {
            return new Account(
                    parts[0],
                    parts[1],
                    parts[2],
                    Double.parseDouble(parts[3])
            );
        }
        return null;
    }
}

class FileManager {

    static final String FILE_NAME = "accounts.txt";

    public static ArrayList<Account> loadAccounts() {

        ArrayList<Account> accounts = new ArrayList<>();

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) {
                file.createNewFile();
            }

            BufferedReader br = new BufferedReader(new FileReader(file));

            String line;

            while ((line = br.readLine()) != null) {

                Account acc = Account.fromFileString(line);

                if (acc != null) {
                    accounts.add(acc);
                }
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error loading accounts");
        }

        return accounts;
    }

    public static void saveAccounts(ArrayList<Account> accounts) {

        try {

            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));

            for (Account acc : accounts) {

                bw.write(acc.toFileString());

                bw.newLine();
            }

            bw.close();

        } catch (Exception e) {

            System.out.println("Error saving accounts");

        }
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");

            System.out.println("1. Create Account");

            System.out.println("2. Deposit");

            System.out.println("3. Withdraw");

            System.out.println("4. View Account");

            System.out.println("5. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    createAccount();
                    break;

                case 2:
                    deposit();
                    break;

                case 3:
                    withdraw();
                    break;

                case 4:
                    viewAccount();
                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");

            }

        }

    }

    static void createAccount() {

        ArrayList<Account> accounts = FileManager.loadAccounts();

        System.out.print("Enter Account Number: ");

        String accNo = sc.next();

        System.out.print("Enter Name: ");

        String name = sc.next();

        System.out.println("Account Type:");

        System.out.println("Savings");

        System.out.println("Current");

        System.out.println("Fixed");

        String type = sc.next();

        System.out.print("Enter Initial Balance: ");

        double balance = sc.nextDouble();

        accounts.add(new Account(accNo, name, type, balance));

        FileManager.saveAccounts(accounts);

        System.out.println("Account Created Successfully");

    }

    static void deposit() {

        ArrayList<Account> accounts = FileManager.loadAccounts();

        System.out.print("Enter Account Number: ");

        String accNo = sc.next();

        for (Account acc : accounts) {

            if (acc.accountNumber.equals(accNo)) {

                System.out.print("Enter Amount: ");

                double amount = sc.nextDouble();

                acc.balance += amount;

                FileManager.saveAccounts(accounts);

                System.out.println("Deposit Successful");

                return;
            }
        }

        System.out.println("Account not found");

    }

    static void withdraw() {

        ArrayList<Account> accounts = FileManager.loadAccounts();

        System.out.print("Enter Account Number: ");

        String accNo = sc.next();

        for (Account acc : accounts) {

            if (acc.accountNumber.equals(accNo)) {

                System.out.print("Enter Amount: ");

                double amount = sc.nextDouble();

                if (amount <= acc.balance) {

                    acc.balance -= amount;

                    FileManager.saveAccounts(accounts);

                    System.out.println("Withdraw Successful");

                } else {

                    System.out.println("Insufficient Balance");

                }

                return;
            }
        }

        System.out.println("Account not found");

    }

    static void viewAccount() {

        ArrayList<Account> accounts = FileManager.loadAccounts();

        System.out.print("Enter Account Number: ");

        String accNo = sc.next();

        for (Account acc : accounts) {

            if (acc.accountNumber.equals(accNo)) {

                System.out.println("\nAccount Number: " + acc.accountNumber);

                System.out.println("Name: " + acc.name);

                System.out.println("Type: " + acc.type);

                System.out.println("Balance: " + acc.balance);

                return;
            }
        }

        System.out.println("Account not found");

    }

}

