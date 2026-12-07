class DigitalWallet {

    int userId;

    String username;

    private double walletBalance;

    DigitalWallet(int id, String name, double balance) {

        userId = id;

        username = name;

        walletBalance = balance >= 0 ? balance : 0;

    }

    void addMoney(double amount) {

        if (amount <= 0) {

            System.out.println("Invalid amount");

        } else {

            walletBalance = walletBalance + amount;

            System.out.println("Added: " + amount + " New Balance: " + walletBalance);

        }

    }

    void makePayment(double amount) {

        if (amount <= 0) {

            System.out.println("Invalid payment amount");

        } else if (amount > walletBalance) {

            System.out.println("Insufficient wallet balance");

        } else {

            walletBalance = walletBalance - amount;

            System.out.println("Paid: " + amount + " Remaining Balance: " + walletBalance);

        }

    }

    void displayBalance() {

        System.out.println("User ID: " + userId + " Username: " + username + " Balance: " + walletBalance);

    }

}

public class ECommerceWallet {

    public static void main(String[] args) {

        DigitalWallet w1 = new DigitalWallet(101, "Dinesh", 1000);

        w1.displayBalance();

        w1.addMoney(-200);

        w1.addMoney(500);

        w1.makePayment(2000);

        w1.makePayment(800);

        w1.displayBalance();

    }

}

