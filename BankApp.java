import java.util.*;
import java.util.Random;

// Base class
class Person {
    protected String name;

    public Person(String name) {
        this.name = name;
    }

    public void displayPersonDetails() {
        System.out.println("Account Holder: " + name);
    }
}

// Abstract class
abstract class Account extends Person {
    protected String accountNumber;
    protected double balance;

    private static int accCounter = 1000; 

    public Account(String name, double initialBalance) {
        super(name);
        this.accountNumber = generateAccountNumber();
        this.balance = initialBalance;
    }

    private String generateAccountNumber() {
        return "ACCT" + (accCounter++);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited Ru " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public abstract void withdraw(double amount);

    public void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        displayPersonDetails();
        System.out.println("Balance: Ru " + balance);
    }
}

// Derived class: Savings
class SavingsAccount extends Account {
    private final double MIN_BALANCE = 500;
    private final double INTEREST_RATE = 4.0; // 4% annual

    public SavingsAccount(String name, double initialBalance) {
        super(name, initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Withdrawn Ru " + amount + " from Savings Account.");
        } else {
            System.out.println("Withdrawal denied. Minimum balance of Ru500 must be maintained.");
        }
    }

    public void addInterest(int months) {
        double interest = (balance * INTEREST_RATE * months) / (100 * 12);
        balance += interest;
        System.out.printf("₹%.2f interest added for %d months.%n", interest, months);
    }
}

// Derived class: Current
class CurrentAccount extends Account {
    private final double OVERDRAFT_LIMIT = 10000;

    public CurrentAccount(String name, double initialBalance) {
        super(name, initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && (balance + OVERDRAFT_LIMIT) >= amount) {
            balance -= amount;
            System.out.println("Withdrawn Ru " + amount + " from Current Account.");
        } else {
            System.out.println("Withdrawal denied. Overdraft limit exceeded.");
        }
    }
}

// Main App
public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Holder Name: ");
        String accHolder = sc.nextLine();
        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        System.out.println("Select Account Type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.print("Enter choice: ");
        int typeChoice = sc.nextInt();

        Account myAccount;

        if (typeChoice == 1) {
            myAccount = new SavingsAccount(accHolder, balance);
        } else if (typeChoice == 2) {
            myAccount = new CurrentAccount(accHolder, balance);
        } else {
            System.out.println("Invalid choice. Defaulting to Savings Account.");
            myAccount = new SavingsAccount(accHolder, balance);
        }

        int choice;
        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Account De");
            if (myAccount instanceof SavingsAccount) {
                System.out.println("4. Add Interest");
                System.out.println("5. Exit");
            } else {
                System.out.println("4. Exit");
            }

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double dep = sc.nextDouble();
                    myAccount.deposit(dep);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double wd = sc.nextDouble();
                    myAccount.withdraw(wd);
                    break;
                case 3:
                    myAccount.displayDetails();
                    break;
                case 4:
                    if (myAccount instanceof SavingsAccount) {
                        System.out.print("Enter number of months: ");
                        int months = sc.nextInt();
                        ((SavingsAccount) myAccount).addInterest(months);
                    } else {
                        System.out.println("Exiting...");
                        choice = 5;
                    }
                    break;
                case 5:
                    if (myAccount instanceof SavingsAccount)
                        System.out.println("Exiting...");
                    else
                        System.out.println("Invalid choice!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (!(myAccount instanceof SavingsAccount && choice == 5) &&
                 !(!(myAccount instanceof SavingsAccount) && choice == 4));

        sc.close();
    }
}
