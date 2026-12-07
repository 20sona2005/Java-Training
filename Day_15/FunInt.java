@FunctionalInterface
interface Bank {

    
    void deposit(double amount);

    
    default void displayBankName() {
        System.out.println("Welcome to Bank");
    }

    
    static void bankRules() {
        System.out.println("Maintain minimum balance");
    }
}

class SBI implements Bank {

    public void deposit(double amount) {
        System.out.println("SBI Deposit: Rs." + amount);
    }
}

class HDFC implements Bank {

    public void deposit(double amount) {
        System.out.println("HDFC Deposit: Rs." + amount);
    }
}

public class FunInt {

    public static void main(String[] args) {

        SBI s = new SBI();
        HDFC h = new HDFC();

        System.out.println("SBI");
        s.deposit(5000);
        s.displayBankName();

        System.out.println();

        System.out.println("HDFC");
        h.deposit(10000);
        h.displayBankName();

        System.out.println();

        Bank.bankRules();
    }
}