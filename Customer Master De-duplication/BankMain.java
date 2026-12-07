// TASK 5
interface OnlineTransaction {
}

@FunctionalInterface
interface InterestCalculator {

    double calculateInterest(double amount, double rate);
}

class BankAccount implements OnlineTransaction {

    int accountNumber;
    String accountHolder;
    double balance;

    BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    void displayAccount() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class BankMain {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(101, "Arun", 50000);

        account.displayAccount();

        if (account instanceof OnlineTransaction) {
            System.out.println("Online Transactions Enabled");
        }

        InterestCalculator calculator = (amount, rate) -> {
            return (amount * rate) / 100;
        };

        double interest = calculator.calculateInterest(50000, 5);

        System.out.println("Interest: " + interest);
    }
}
