package Day_18;

/*public class DemoExc {

    public static void main(String[] args) {

        int balance = 2500;
        int withdrawAmount = 3000;

        try {

            if (withdrawAmount > balance) {
                throw new InsufficientBalanceException("Insufficient bank balance");
            }

            balance = balance - withdrawAmount;

            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance: " + balance);

        }
        catch (InsufficientBalanceException e) {

            System.out.println(e.getMessage());

        }
    }
}*/

public class DemoExc {

    static void withdraw(int balance, int withdrawAmount)
            throws InsufficientBalanceException {

        if (withdrawAmount > balance) {
            throw new InsufficientBalanceException("Insufficient bank balance");
        }

        balance = balance - withdrawAmount;

        System.out.println("Withdrawal successful");
        System.out.println("Remaining balance: " + balance);
    }

    public static void main(String[] args) {

        int balance = 2500;
        int withdrawAmount = 3000;

        try {
            withdraw(balance, withdrawAmount);
        }
        catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}