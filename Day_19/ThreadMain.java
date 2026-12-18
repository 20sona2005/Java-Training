package Day_19;

/*class Thread1 extends Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }
}

class Thread2 extends Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }
}

public class ThreadMain {

    public static void main(String[] args) {

        Thread1 t1 = new Thread1();
        Thread2 t2 = new Thread2();

        t1.start();
        t2.start();

        System.out.println("hello");
    }
}*/


class Payment extends Thread {

    public void run() {
        System.out.println("Starting the payment process");
        System.out.println("Payment confirmed");
    }
}

class UpdateStock extends Thread {

    public void run() {
        System.out.println("Stock updated successfully");
    }
}

class SendConfirmation extends Thread {

    public void run() {
        System.out.println("Order confirmation sent");
    }
}

public class ThreadMain {

    public static void main(String[] args) {

        Payment t1 = new Payment();
        UpdateStock t2 = new UpdateStock();
        SendConfirmation t3 = new SendConfirmation();

        t1.start();
        t2.start();
        t3.start();
    }
}

