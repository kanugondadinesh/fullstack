class Notification {

    void sendNotification(String message) {

        System.out.println("Sending Notification: " + message);

    }

}

class EmailNotification extends Notification {

    @Override

    void sendNotification(String message) {

        System.out.println("Email Notification Sent: " + message);

    }

}

class SMSNotification extends Notification {

    @Override

    void sendNotification(String message) {

        System.out.println("SMS Notification Sent: " + message);

    }

}

class PushNotification extends Notification {

    @Override

    void sendNotification(String message) {

        System.out.println("Push Notification Sent: " + message);

    }

}

public class NotificationManagement {

    public static void main(String[] args) {

        Notification n1 = new EmailNotification();

        Notification n2 = new SMSNotification();

        Notification n3 = new PushNotification();

        n1.sendNotification("Your order has been shipped");

        n2.sendNotification("Your OTP is 4589");

        n3.sendNotification("You have a new friend request");

    }

}

