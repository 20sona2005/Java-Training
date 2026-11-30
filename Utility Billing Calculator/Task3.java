
import java.util.Scanner;

public class Task3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.print("Enter electricity bill amount: ");
        double bill = sc.nextDouble();

        System.out.print("Is payment late? (true/false): ");
        boolean isLate = sc.nextBoolean();

        System.out.print("Is payment made online? (true/false): ");
        boolean isOnline = sc.nextBoolean();

        double surcharge = 0;
        double rebate = 0;

        // Apply 5% surcharge for late payment
        if (isLate && bill > 0) {
            surcharge = bill * 0.05;
        }

        // Apply 2% rebate for online payment
        if (isOnline && bill > 0) {
            rebate = bill * 0.02;
        }

        // Operator precedence:
        // Multiplication (*) is evaluated before addition (+) and subtraction (-).
        // Parentheses are used to make the calculation clear.
        double finalBill = (bill + surcharge) - rebate;

        System.out.println("\n----- BILL DETAILS -----");
        System.out.println("Original Bill: Rs. " + bill);
        System.out.println("Late Surcharge: Rs. " + surcharge);
        System.out.println("Online Rebate: Rs. " + rebate);
        System.out.println("Final Bill: Rs. " + finalBill);

        sc.close();
    }
}
