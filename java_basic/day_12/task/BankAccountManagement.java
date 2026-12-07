class BankAccount {

    String accountNumber;

    String accountHolderName;

    double balance;

    BankAccount(String accNo, String name, double bal) {

        accountNumber = accNo;

        accountHolderName = name;

        balance = bal;

    }

    void deposit(double amount) {

        balance = balance + amount;

        System.out.println("Deposited: " + amount);

    }

    void withdraw(double amount) {

        if (amount > balance) {

            System.out.println("Insufficient balance");

        } else {

            balance = balance - amount;

            System.out.println("Withdrawn: " + amount);

        }

    }

    void displayBalance() {

        System.out.println(accountNumber + " " + accountHolderName + " " + balance);

    }

}

public class BankAccountManagement {

    public static void main(String[] args) {

        BankAccount acc1 = new BankAccount("101", "Dinesh", 5000);

        BankAccount acc2 = new BankAccount("102", "Arjun", 3000);

        acc1.displayBalance();

        acc1.deposit(1000);

        acc1.withdraw(2000);

        acc1.displayBalance();

        acc2.displayBalance();

        acc2.withdraw(4000);

        acc2.displayBalance();

    }

}