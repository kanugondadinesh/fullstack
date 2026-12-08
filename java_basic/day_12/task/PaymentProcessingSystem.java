class Payment {

    double amount;

    Payment(double amt) {

        amount = amt;

    }

    void processPayment() {

        System.out.println("Processing payment of " + amount);

    }

}

class UPIPayment extends Payment {

    String upiId;

    UPIPayment(double amt, String id) {

        super(amt);

        upiId = id;

    }

    @Override

    void processPayment() {

        System.out.println("UPI Payment Confirmed -> UPI ID: " + upiId + " Amount: " + amount);

    }

}

class CardPayment extends Payment {

    String cardNumber;

    CardPayment(double amt, String cardNo) {

        super(amt);

        cardNumber = cardNo;

    }

    @Override

    void processPayment() {

        System.out.println("Card Payment Confirmed -> Card No: " + cardNumber + " Amount: " + amount);

    }

}

class NetBankingPayment extends Payment {

    String bankName;

    NetBankingPayment(double amt, String bank) {

        super(amt);

        bankName = bank;

    }

    @Override

    void processPayment() {

        System.out.println("NetBanking Payment Confirmed -> Bank: " + bankName + " Amount: " + amount);

    }

}

public class PaymentProcessingSystem {

    public static void main(String[] args) {

        Payment p1 = new UPIPayment(1500, "dinesh@upi");

        Payment p2 = new CardPayment(3500, "1234-5678-9012-3456");

        Payment p3 = new NetBankingPayment(5000, "SBI");

        p1.processPayment();

        p2.processPayment();

        p3.processPayment();

    }

}

