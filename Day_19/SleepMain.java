package Day_19;


/*class Clock extends Thread {

    public void run() {

        for (int i = 1; i <= 10; i++) {

            System.out.println(i);

            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class SleepMain {

    public static void main(String[] args) {

        Clock t1 = new Clock();

        t1.start();
    }
}*/


class VerifyApplication implements Runnable {
    public void run() {
        System.out.println("Verifying student application");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Application verified");

        Thread t2 = new Thread(new VerifyDocuments());
        t2.start();
    }
}

class VerifyDocuments implements Runnable {
    public void run() {
        System.out.println("Checking student documents");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Documents verified");

        Thread t3 = new Thread(new ConfirmAdmission());
        t3.start();
    }
}

class ConfirmAdmission implements Runnable {
    public void run() {
        System.out.println("Processing admission confirmation");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Admission confirmed successfully");
    }
}

public class SleepMain {
    public static void main(String[] args) {

        Thread t1 = new Thread(new VerifyApplication());
        t1.start();
    }
}

