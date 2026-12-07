// TASK 4

interface Notification {

    void sendNotification(String message);

    default void showStatus() {
        System.out.println("Notification service is active");
    }

    static void displayHospitalName() {
        System.out.println("ABC Hospital");
    }
}

class EmailNotification implements Notification {

    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

class SMSNotification implements Notification {

    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

public class HospitalMain {

    public static void main(String[] args) {

        EmailNotification email = new EmailNotification();

        SMSNotification sms = new SMSNotification();

        email.sendNotification("Your appointment is confirmed");

        sms.sendNotification("Your appointment is at 10 AM");

        email.showStatus();

        sms.showStatus();

        Notification.displayHospitalName();
    }
}