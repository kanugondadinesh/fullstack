class Account {

    String accountNumber;

    String holderName;

    double balance;

    Account(String accNo, String name, double bal) {

        accountNumber = accNo;

        holderName = name;

        balance = bal;

    }

    void displayDetails() {

        System.out.println("Account: " + accountNumber + " Holder: " + holderName + " Balance: " + balance);

    }

}

class SavingsAccount extends Account {

    double interestRate;

    SavingsAccount(String accNo, String name, double bal, double rate) {

        super(accNo, name, bal);

        interestRate = rate;

        
    }

    double calculateInterest() {

        return balance * interestRate / 100;

    }

    @Override

    void displayDetails() {

        double interest = calculateInterest();

        System.out.println("Savings Account -> No: " + accountNumber + " Holder: " + holderName + " Balance: " + balance + " Interest: " + interest + " Total: " + (balance + interest));

    }

}

class CurrentAccount extends Account {

    double serviceCharge;

    CurrentAccount(String accNo, String name, double bal, double charge) {

        super(accNo, name, bal);

        serviceCharge = charge;

    }

    double calculateServiceCharge() {

        return balance < 5000 ? serviceCharge : 0;

    }

    @Override

    void displayDetails() {

        double charge = calculateServiceCharge();

        System.out.println("Current Account -> No: " + accountNumber + " Holder: " + holderName + " Balance: " + balance + " Service Charge: " + charge + " Net Balance: " + (balance - charge));

    }

}

class FixedDepositAccount extends Account {

    double interestRate;

    int years;

    FixedDepositAccount(String accNo, String name, double bal, double rate, int yr) {

        super(accNo, name, bal);

        interestRate = rate;

        years = yr;

    }

    double calculateMaturityAmount() {

        return balance + (balance * interestRate * years / 100);

    }

    @Override

    void displayDetails() {

        System.out.println("Fixed Deposit -> No: " + accountNumber + " Holder: " + holderName + " Principal: " + balance + " Years: " + years + " Maturity Amount: " + calculateMaturityAmount());

    }

}

public class BankingAccountTypes {

    public static void main(String[] args) {

        Account a1 = new SavingsAccount("SA101", "Dinesh", 10000, 4.0);

        Account a2 = new CurrentAccount("CA102", "Arjun", 4000, 250);

        Account a3 = new FixedDepositAccount("FD103", "Priya", 50000, 7.0, 3);

        a1.displayDetails();

        a2.displayDetails();

        a3.displayDetails();

    }

}

