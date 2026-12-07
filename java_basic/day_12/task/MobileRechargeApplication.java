class MobileRecharge {

    private String mobileNumber;

    private String operator;

    private double rechargeAmount;

    private int validity;

    MobileRecharge(String number, String op) {

        mobileNumber = number;

        operator = op;

        rechargeAmount = 0;

        validity = 0;

    }

    public double getRechargeAmount() {

        return rechargeAmount;

    }

    boolean validateMobileNumber() {

        return mobileNumber != null && mobileNumber.length() == 10 && mobileNumber.matches("\\d+");

    }

    void doRecharge(double amount, int days) {

        if (!validateMobileNumber()) {

            System.out.println("Invalid mobile number");

        } else if (amount <= 0) {

            System.out.println("Invalid recharge amount");

        } else {

            rechargeAmount = rechargeAmount + amount;

            validity = days;

            System.out.println("Recharge Confirmed -> Mobile: " + mobileNumber + " Operator: " + operator + " Recharged: " + amount + " Balance: " + rechargeAmount + " Validity: " + validity + " days");

        }

    }

}

public class MobileRechargeApplication {

    public static void main(String[] args) {

        MobileRecharge r1 = new MobileRecharge("9848012345", "Jio");

        r1.doRecharge(-50, 28);

        r1.doRecharge(299, 28);

        System.out.println("Current Recharge Balance: " + r1.getRechargeAmount());

        MobileRecharge r2 = new MobileRecharge("12345", "Airtel");

        r2.doRecharge(199, 24);

    }

}

