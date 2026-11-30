
import java.util.Scanner;

public class Task4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("----- 12 MONTH ELECTRICITY STATEMENT -----");

        double monthlyBill = 500;

        for (int month = 1; month <= 12; month++) {

            System.out.printf("Month %2d : Rs. %.2f%n", month, monthlyBill);
        }

        System.out.println("\n----- METER READING -----");

        int reading;

        do {
            System.out.print("Enter meter reading (0 to stop): ");
            reading = sc.nextInt();

            if (reading > 0) {
                System.out.println("Meter reading recorded: " + reading);
            } 
            else if (reading < 0) {
                System.out.println("Invalid meter reading");
            }

        } while (reading != 0);

        System.out.println("Meter reading process completed.");

        sc.close();
    }
}
