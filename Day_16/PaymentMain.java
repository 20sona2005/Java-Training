package Day_16;

@FunctionalInterface
interface Payment {

    void pay(double amount);

    static void paymentInfo() {
        System.out.println("Welcome to Online Payment System");
    }

    default void receipt() {
        System.out.println("Payment receipt generated successfully");
    }
}

public class PaymentMain {
    public static void main(String[] args) {


        Payment.paymentInfo();

        System.out.println();

        Payment creditCard = (amount) -> {
            System.out.println("Credit Card Payment: Rs. " + amount);
        };

        creditCard.pay(5000);
        creditCard.receipt();


        System.out.println();

        Payment upi = (amount) -> {
            System.out.println("UPI Payment: Rs. " + amount);
        };

        upi.pay(2000);
        upi.receipt();

        System.out.println();

        Payment netBanking = (amount) -> {
            System.out.println("Net Banking Payment: Rs. " + amount);
        };

        netBanking.pay(10000);
        netBanking.receipt();
    }
}
