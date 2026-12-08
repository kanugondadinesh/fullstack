interface PaymentGateway {

    void makePayment(double amount);

    void refundPayment(double amount);

}

class UPI implements PaymentGateway {

    String upiId;

    UPI(String id) {

        upiId = id;

    }

    @Override

    public void makePayment(double amount) {

        System.out.println("UPI Payment of " + amount + " done using " + upiId);

    }

    @Override

    public void refundPayment(double amount) {

        System.out.println("UPI Refund of " + amount + " credited to " + upiId);

    }

}

class CreditCard implements PaymentGateway {

    String cardNumber;

    CreditCard(String cardNo) {

        cardNumber = cardNo;

    }

    @Override

    public void makePayment(double amount) {

        System.out.println("Credit Card Payment of " + amount + " done using Card " + cardNumber);

    }

    @Override

    public void refundPayment(double amount) {

        System.out.println("Credit Card Refund of " + amount + " credited to Card " + cardNumber);

    }

}

class DebitCard implements PaymentGateway {

    String cardNumber;

    DebitCard(String cardNo) {

        cardNumber = cardNo;

    }

    @Override

    public void makePayment(double amount) {

        System.out.println("Debit Card Payment of " + amount + " done using Card " + cardNumber);

    }

    @Override

    public void refundPayment(double amount) {

        System.out.println("Debit Card Refund of " + amount + " credited to Card " + cardNumber);

    }

}

public class OnlineShoppingPaymentGateway {

    public static void main(String[] args) {

        PaymentGateway p1 = new UPI("dinesh@upi");

        PaymentGateway p2 = new CreditCard("1111-2222-3333-4444");

        PaymentGateway p3 = new DebitCard("5555-6666-7777-8888");

        p1.makePayment(1200);

        p1.refundPayment(300);

        p2.makePayment(4500);

        p2.refundPayment(1000);

        p3.makePayment(2000);

        p3.refundPayment(500);

    }

}

